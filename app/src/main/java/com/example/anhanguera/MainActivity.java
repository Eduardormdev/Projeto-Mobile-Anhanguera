package com.example.anhanguera;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText etNome, etEmail;
    private CheckBox cbBacon, cbQueijo, cbOnionRings;
    private Button btnMais, btnMenos, btnEnviar;
    private TextView tvQuantidade, tvResumo, tvPreco;

    private int quantidade = 1;
    private final int PRECO_BASE = 20;
    private final int PRECO_BACON = 2;
    private final int PRECO_QUEIJO = 2;
    private final int PRECO_ONION = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referências dos elementos
        etNome = findViewById(R.id.etNome);
        etEmail = findViewById(R.id.editTextEmail); // <<< campo de email
        cbBacon = findViewById(R.id.cbBacon);
        cbQueijo = findViewById(R.id.cbQueijo);
        cbOnionRings = findViewById(R.id.cbOnionRings);
        btnMais = findViewById(R.id.btnMais);
        btnMenos = findViewById(R.id.btnMenos);
        btnEnviar = findViewById(R.id.btnEnviar);
        tvQuantidade = findViewById(R.id.tvQuantidade);
        tvResumo = findViewById(R.id.tvResumo);
        tvPreco = findViewById(R.id.tvPreco);

        tvQuantidade.setText(String.valueOf(quantidade));

        // Funções de aumentar e diminuir
        btnMais.setOnClickListener(v -> somar());
        btnMenos.setOnClickListener(v -> subtrair());

        // Função enviar pedido
        btnEnviar.setOnClickListener(v -> enviarPedido());
    }

    private void somar() {
        quantidade++;
        tvQuantidade.setText(String.valueOf(quantidade));
        atualizarPreco();
    }

    private void subtrair() {
        if (quantidade > 1) {
            quantidade--;
            tvQuantidade.setText(String.valueOf(quantidade));
            atualizarPreco();
        }
    }

    private void atualizarPreco() {
        int total = calcularPreco();
        tvPreco.setText("Preço total: R$ " + total);
    }

    private int calcularPreco() {
        int total = PRECO_BASE;

        if (cbBacon.isChecked()) total += PRECO_BACON;
        if (cbQueijo.isChecked()) total += PRECO_QUEIJO;
        if (cbOnionRings.isChecked()) total += PRECO_ONION;

        return total * quantidade;
    }

    private void enviarPedido() {
        String nome = etNome.getText().toString().trim();
        String emailDestino = etEmail.getText().toString().trim();

        String bacon = cbBacon.isChecked() ? "Sim" : "Não";
        String queijo = cbQueijo.isChecked() ? "Sim" : "Não";
        String onion = cbOnionRings.isChecked() ? "Sim" : "Não";
        int total = calcularPreco();

        String resumo = "Nome do cliente: " + nome + "\n" +
                "Tem Bacon? " + bacon + "\n" +
                "Tem Queijo? " + queijo + "\n" +
                "Tem Onion Rings? " + onion + "\n" +
                "Quantidade: " + quantidade + "\n" +
                "Preço final: R$ " + total;

        tvResumo.setText(resumo);

        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{emailDestino});
        intent.putExtra(Intent.EXTRA_SUBJECT, "Pedido de " + nome);
        intent.putExtra(Intent.EXTRA_TEXT, resumo);

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }
    }
}
