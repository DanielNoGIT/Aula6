package com.example.aula6;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SegundaTela extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_segunda_tela);

        TextView resultado = findViewById(R.id.textView2);

        int valorDiaria = getIntent().getIntExtra("chaveValorDiaria", 0);
        String nomeHospede = getIntent().getStringExtra("chaveNomeHospede");
        String qtdHospedes = getIntent().getStringExtra("chaveQtdHospedes");
        String qtdDiarias = getIntent().getStringExtra("chaveQtdDiarias");

        int qtdDiariasInt = Integer.parseInt(qtdDiarias);
        int qtdHospedesInt = Integer.parseInt(qtdHospedes);

        // a diaria custa 180
        // alem disso a diaria é calculada por hospede
        double valorTotal = valorDiaria * qtdDiariasInt * qtdHospedesInt;

        resultado.setText("Prezado(a) senhor(a) " + nomeHospede + "\n Sua estadia total custou: R$ " +valorTotal);

    }
}