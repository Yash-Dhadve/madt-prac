package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText getnum;
    Button Check;
    TextView labelResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getnum = findViewById(R.id.getnum);
        Check = findViewById(R.id.Check);
        labelResult = findViewById(R.id.labelResult);

        Check.setOnClickListener(v -> {
            String input = getnum.getText().toString();
            if (input.isEmpty()) {
                labelResult.setText("Please enter a number");
                return;
            }

            if (isPalindrome(input)) {
                labelResult.setText(input + " is a Palindrome");
            } else {
                labelResult.setText(input + " is NOT a Palindrome");
            }
        });
    }

    private boolean isPalindrome(String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        return s.equals(reversed);
    }
}
