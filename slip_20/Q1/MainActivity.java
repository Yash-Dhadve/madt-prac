package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText e1, e2;
    TextView t1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        e1 = findViewById(R.id.num1);
        e2 = findViewById(R.id.num2);
        t1 = findViewById(R.id.result);
    }

    public void checkNumbers(View v) {
        String s1 = e1.getText().toString();
        String s2 = e2.getText().toString();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        int n1 = Integer.parseInt(s1);
        int n2 = Integer.parseInt(s2);

        // Logic: Reject if BOTH numbers > 20
        if (n1 > 20 && n2 > 20) {
            Toast.makeText(this, "Both numbers > 20. Rejected. Enter again.", Toast.LENGTH_LONG).show();
            e1.setText("");
            e2.setText("");
            t1.setText("");
        } else {
            t1.setText("Number 1: " + n1 + "\nNumber 2: " + n2);
        }
    }
}
