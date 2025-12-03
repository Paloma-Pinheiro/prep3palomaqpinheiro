package br.edu.fateczl.prep3pdqp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    EditText etNumero;
    Button btnCalcular;
    TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etNumero = findViewById(R.id.et_numero);
        btnCalcular = findViewById(R.id.btn_calcular);
        tvResultado = findViewById(R.id.tv_resultado);
        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularSerie();
            }
        });
    }
    private void calcularSerie() {
        String textoDigitado = etNumero.getText().toString();

        if (textoDigitado.isEmpty()) {
            etNumero.setError("Digite um número!");
            return;
        }

        int n = Integer.parseInt(textoDigitado);

        if (n <= 0 || n >= 20) {
            Toast.makeText(getApplicationContext(), "O número deve ser entre 0 e 20 (ex: 1 a 19)", Toast.LENGTH_LONG).show();
            etNumero.setText("");
            tvResultado.setText("");
            return;
        }

        int h = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                h = h + (1 * i);
            } else {
                h = h + (2 * i);
            }
        }

        tvResultado.setText("H = " + h);
    }
}