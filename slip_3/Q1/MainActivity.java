package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etNum;
    Button btnCheck;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum = findViewById(R.id.etNum);
        btnCheck = findViewById(R.id.btnCheck);
        tvResult = findViewById(R.id.tvResult);

        btnCheck.setOnClickListener(v -> {
            String input = etNum.getText().toString();
            if (input.isEmpty()) {
                tvResult.setText("Please enter a number");
                return;
            }

            int num = Integer.parseInt(input);
            if (isArmstrong(num)) {
                tvResult.setText(num + " is an Armstrong Number");
            } else {
                tvResult.setText(num + " is NOT an Armstrong Number");
            }
        });
    }

    private boolean isArmstrong(int n) {
        int temp = n, sum = 0, digits = 0;
        
        // Find number of digits
        String s = String.valueOf(n);
        digits = s.length();

        while (temp > 0) {
            int lastDigit = temp % 10;
            sum += (int) Math.pow(lastDigit, digits);
            temp = temp / 10;
        }
        return sum == n;
    }
}
