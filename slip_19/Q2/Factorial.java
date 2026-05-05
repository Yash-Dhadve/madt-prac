package com.lightninglabs.menu;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Factorial extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_factorial);

        EditText et = findViewById(R.id.editTextNumber);
        TextView tv = findViewById(R.id.textView);

        findViewById(R.id.button).setOnClickListener(v -> {
            String val = et.getText().toString();
            if (!val.isEmpty()) {
                int n = Integer.parseInt(val);
                long f = 1;
                for (int i = 1; i <= n; i++) f *= i;
                tv.setText("Factorial: " + f);
            }
        });
    }
}
