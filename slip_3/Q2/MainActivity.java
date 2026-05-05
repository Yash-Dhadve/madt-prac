package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText etPhone;
    Button btnValidate;
    TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPhone = findViewById(R.id.etPhone);
        btnValidate = findViewById(R.id.btnValidate);
        tvStatus = findViewById(R.id.tvStatus);

        btnValidate.setOnClickListener(v -> {
            String phone = etPhone.getText().toString().trim();
            
            if (isValidPhone(phone)) {
                tvStatus.setText("Valid Phone Number");
            } else {
                tvStatus.setText("Invalid Phone Number");
            }
        });
    }

    private boolean isValidPhone(String phone) {
        // Check if length is 6 to 8
        if (phone.length() < 6 || phone.length() > 8) {
            return false;
        }

        // Check area code
        boolean areaCodeValid = phone.startsWith("040") || 
                              phone.startsWith("041") || 
                              phone.startsWith("050") || 
                              phone.startsWith("0400") || 
                              phone.startsWith("044");

        return areaCodeValid;
    }
}
