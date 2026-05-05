package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etInput, etOutput;
    RadioGroup rgOperations;
    Button btnClick;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etInput = findViewById(R.id.etInput);
        etOutput = findViewById(R.id.etOutput);
        rgOperations = findViewById(R.id.rgOperations);
        btnClick = findViewById(R.id.btnClick);

        btnClick.setOnClickListener(v -> {
            String input = etInput.getText().toString();
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter a string", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedId = rgOperations.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Please select an operation", Toast.LENGTH_SHORT).show();
                return;
            }

            String result = "";
            if (selectedId == R.id.rbUpper) {
                result = input.toUpperCase();
            } else if (selectedId == R.id.rbLower) {
                result = input.toLowerCase();
            } else if (selectedId == R.id.rbRight5) {
                if (input.length() >= 5) {
                    result = input.substring(input.length() - 5);
                } else {
                    result = input;
                }
            } else if (selectedId == R.id.rbLeft5) {
                if (input.length() >= 5) {
                    result = input.substring(0, 5);
                } else {
                    result = input;
                }
            }

            etOutput.setText(result);
        });
    }
}
