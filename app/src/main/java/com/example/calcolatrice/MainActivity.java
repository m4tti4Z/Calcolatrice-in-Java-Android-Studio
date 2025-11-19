package com.example.calcolatrice;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText number1, number2;
    Button btnAdd, btnSub, btnMul, btnDiv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Collegamento con gli ID dell’XML
        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);

        btnAdd = findViewById(R.id.btn_add);
        btnSub = findViewById(R.id.btn_sub);
        btnMul = findViewById(R.id.btn_mul);
        btnDiv = findViewById(R.id.btn_div);

        // Operazione: Addizione
        btnAdd.setOnClickListener(v -> calculate("+"));

        // Sottrazione
        btnSub.setOnClickListener(v -> calculate("-"));

        // Moltiplicazione
        btnMul.setOnClickListener(v -> calculate("*"));

        // Divisione
        btnDiv.setOnClickListener(v -> calculate("/"));
    }

    // Funzione per evitare di ripetere 4 volte lo stesso codice
    private void calculate(String op) {

        // Controllo: campi vuoti
        if (number1.getText().toString().isEmpty() ||
                number2.getText().toString().isEmpty()) {
            Toast.makeText(this, "Inserisci entrambi i numeri", Toast.LENGTH_SHORT).show();
            return;
        }

        // Prendo i numeri
        double num1 = Double.parseDouble(number1.getText().toString());
        double num2 = Double.parseDouble(number2.getText().toString());
        double result = 0;

        // Scelta operazione
        switch (op) {
            case "+":
                result = num1 + num2;
                break;

            case "-":
                result = num1 - num2;
                break;

            case "*":
                result = num1 * num2;
                break;

            case "/":
                if (num2 == 0) {
                    Toast.makeText(this, "Impossibile dividere per zero", Toast.LENGTH_SHORT).show();
                    return;
                }
                result = num1 / num2;
                break;
        }

        // Mostra risultato
        Toast.makeText(this, "Risultato: " + result, Toast.LENGTH_LONG).show();
    }
}
