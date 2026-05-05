package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvDisplayName = findViewById(R.id.tvDisplayName);
        Button btnBack = findViewById(R.id.btnBack);

        // Receive the name from the Intent
        String playerName = getIntent().getStringExtra("PLAYER_NAME");
        if (playerName != null) {
            tvDisplayName.setText(playerName);
        }

        // Back button to finish this activity and return to the first one
        btnBack.setOnClickListener(v -> finish());
    }
}
