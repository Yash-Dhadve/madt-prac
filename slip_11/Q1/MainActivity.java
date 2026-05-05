package com.lightninglabs.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText num1, num2;
    Button btnPower, btnAverage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        btnPower = findViewById(R.id.btnPower);
        btnAverage = findViewById(R.id.btnAverage);

        btnPower.setOnClickListener(v -> {
            String s1 = num1.getText().toString();
            String s2 = num2.getText().toString();
            if(!s1.isEmpty() && !s2.isEmpty()) {
                double n1 = Double.parseDouble(s1);
                double n2 = Double.parseDouble(s2);
                double res = Math.pow(n1, n2);
                gotoResult(res);
            }
        });

        btnAverage.setOnClickListener(v -> {
            String s1 = num1.getText().toString();
            String s2 = num2.getText().toString();
            if(!s1.isEmpty() && !s2.isEmpty()) {
                double n1 = Double.parseDouble(s1);
                double n2 = Double.parseDouble(s2);
                double res = (n1 + n2) / 2;
                gotoResult(res);
            }
        });
    }

    private void gotoResult(double result) {
        Intent i = new Intent(this, SecondActivity.class);
        i.putExtra("res", result);
        startActivity(i);
    }
}
