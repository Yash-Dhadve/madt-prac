package com.lightninglabs.menu;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Sum extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sum);

        EditText et = findViewById(R.id.editTextNumber);
        TextView tv = findViewById(R.id.textView);

        findViewById(R.id.button).setOnClickListener(v -> {
            String val = et.getText().toString();
            if (!val.isEmpty()) {
                int n = Integer.parseInt(val), s = 0;
                while (n > 0) {
                    s += n % 10;
                    n /= 10;
                }
                tv.setText("Sum of Digits: " + s);
            }
        });
    }
}
