package com.example.calculadora;
import android.widget.ArrayAdapter;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtCaja1, edtCaja2;
    TextView txtResultado;
    AppCompatButton btnCalcular;

    Spinner SpinnerOperacion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtCaja1 = findViewById(R.id.edtCaja1);
        edtCaja2 = findViewById(R.id.edtCaja2);
        txtResultado = findViewById(R.id.txtResultado);
        btnCalcular = findViewById(R.id.btnCalcular);
        Spinner spinnerOperacion = findViewById(R.id.spinnerOperacion);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.operaciones_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerOperacion.setAdapter(adapter);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String val1 = edtCaja1.getText().toString();
                String val2 = edtCaja2.getText().toString();
                int a = Integer.parseInt(val1);
                int b = Integer.parseInt(val2);

                if(val1.isEmpty() || val2.isEmpty()){
                    Toast.makeText(MainActivity.this, "Por favor digita todos los campos", Toast.LENGTH_LONG).show();
                    return;
                }

                String operacion = spinnerOperacion.getSelectedItem().toString();
                double resultado = 0;
                boolean error = false;
                switch (operacion) {
                    case "+":
                        resultado = a + b;
                        break;
                    case "-":
                        resultado = a - b;
                        break;
                    case "*":
                        resultado = a * b;
                        break;
                    case "/":
                        if (b == 0) {
                            Toast.makeText(MainActivity.this, "Error: División por cero", Toast.LENGTH_LONG).show();
                            error = true;
                        } else {
                            resultado = a / b;
                        }
                        break;
                    default:
                        Toast.makeText(MainActivity.this, "Operación no válida", Toast.LENGTH_LONG).show();
                        error = true;
                }
                if (!error) {
                    // Mostrar resultado (sin decimales si es entero)
                    if (resultado == (int) resultado) {
                        txtResultado.setText(String.valueOf((int) resultado));
                    } else {
                        txtResultado.setText(String.valueOf(resultado));
                    }
                }


            }
        });

    }
}