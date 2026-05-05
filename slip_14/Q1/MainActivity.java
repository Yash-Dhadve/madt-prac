package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNumber;
    Button btnCalculate;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumber = findViewById(R.id.etNumber);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateFactorial();
            }
        });
    }

    private void calculateFactorial() {
        String input = etNumber.getText().toString().trim();

        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter a number", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int n = Integer.parseInt(input);
            
            if (n < 0) {
                tvResult.setText("Error: Number must be non-negative");
                return;
            }

            // Using long to handle larger results (up to 20!)
            long fact = 1;
            for (int i = 1; i <= n; i++) {
                fact = fact * i;
            }

            tvResult.setText("Factorial of " + n + " is: " + fact);
            
        } catch (NumberFormatException e) {
            tvResult.setText("Error: Invalid number format");
        }
    }
}
