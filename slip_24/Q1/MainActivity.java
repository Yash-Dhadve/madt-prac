package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText editInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        editInput = findViewById(R.id.editInput);
    }

    // Function for LowerCase Button
    public void showLower(View v) {
        String input = editInput.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter text", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, input.toLowerCase(), Toast.LENGTH_SHORT).show();
        }
    }

    // Function for UpperCase Button
    public void showUpper(View v) {
        String input = editInput.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter text", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, input.toUpperCase(), Toast.LENGTH_SHORT).show();
        }
    }
}
