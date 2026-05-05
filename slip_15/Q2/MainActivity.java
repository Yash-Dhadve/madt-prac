package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etAccNum, etBalance;
    Button btnCreate, btnBalance, btnDeposit, btnWithdraw;
    double currentBalance = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etAccNum = findViewById(R.id.etAccNum);
        etBalance = findViewById(R.id.etBalance);
        btnCreate = findViewById(R.id.btnCreate);
        btnBalance = findViewById(R.id.btnBalance);
        btnDeposit = findViewById(R.id.btnDeposit);
        btnWithdraw = findViewById(R.id.btnWithdraw);

        btnCreate.setOnClickListener(v -> {
            String accNum = etAccNum.getText().toString();
            if (accNum.isEmpty()) {
                Toast.makeText(this, "Enter Account Number", Toast.LENGTH_SHORT).show();
            } else {
                currentBalance = 0.0; // Reset balance for new account
                Toast.makeText(this, "Account Created Successfully", Toast.LENGTH_SHORT).show();
            }
        });

        btnBalance.setOnClickListener(v -> {
            Toast.makeText(this, "Current Balance: " + currentBalance, Toast.LENGTH_LONG).show();
        });

        btnDeposit.setOnClickListener(v -> {
            String amountStr = etBalance.getText().toString();
            if (amountStr.isEmpty()) {
                Toast.makeText(this, "Enter Amount to Deposit", Toast.LENGTH_SHORT).show();
            } else {
                double amount = Double.parseDouble(amountStr);
                currentBalance += amount;
                Toast.makeText(this, "Deposited: " + amount + "\nNew Balance: " + currentBalance, Toast.LENGTH_SHORT).show();
                etBalance.setText("");
            }
        });

        btnWithdraw.setOnClickListener(v -> {
            String amountStr = etBalance.getText().toString();
            if (amountStr.isEmpty()) {
                Toast.makeText(this, "Enter Amount to Withdraw", Toast.LENGTH_SHORT).show();
            } else {
                double amount = Double.parseDouble(amountStr);
                if (amount > currentBalance) {
                    Toast.makeText(this, "Insufficient Balance", Toast.LENGTH_SHORT).show();
                } else {
                    currentBalance -= amount;
                    Toast.makeText(this, "Withdrawn: " + amount + "\nNew Balance: " + currentBalance, Toast.LENGTH_SHORT).show();
                    etBalance.setText("");
                }
            }
        });
    }
}
