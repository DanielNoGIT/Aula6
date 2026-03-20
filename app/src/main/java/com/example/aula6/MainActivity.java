package com.example.aula6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText nomeHospede = findViewById(R.id.editTextText);
        EditText qtdHospedes = findViewById(R.id.editTextNumber);
        EditText qtdDiarias = findViewById(R.id.editTextNumber2);

        Button calcularReserva = findViewById(R.id.button);

        TextView resultado = findViewById(R.id.textView);

        calcularReserva.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // a diaria custa 180
                // alem disso a diaria é calculada por hospede
                int valorDiaria = 180;
                String qtdHospedesStr = qtdHospedes.getText().toString();
                String qtdDiariasStr = qtdDiarias.getText().toString();
                String nomeHospedeStr = nomeHospede.getText().toString();
                resultado.setText("O valor será exibido na\n próxima tela:");

                Intent intent = new Intent(MainActivity.this, SegundaTela.class);
                intent.putExtra("chaveValorDiaria", valorDiaria);
                intent.putExtra("chaveQtdHospedes", qtdHospedesStr);
                intent.putExtra("chaveQtdDiarias", qtdDiariasStr);
                intent.putExtra("chaveNomeHospede", nomeHospedeStr);
                startActivity(intent);

            }
        });
    }
}