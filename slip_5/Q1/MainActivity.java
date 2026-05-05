package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnShowAlert;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnShowAlert = findViewById(R.id.btnShowAlert);

        btnShowAlert.setOnClickListener(v -> {
            // 1. Instantiate an AlertDialog.Builder with its constructor
            AlertDialog.Builder builder = new AlertDialog.Builder(this);

            // 2. Chain together various setter methods to set the dialog characteristics
            builder.setTitle("Exit Alert")
                   .setMessage("Do you want to close this app?")
                   .setCancelable(false) // User must click a button
                   .setPositiveButton("Yes", (dialog, id) -> {
                       // Action for "Yes" button
                       finish();
                       Toast.makeText(this, "Closing...", Toast.LENGTH_SHORT).show();
                   })
                   .setNegativeButton("No", (dialog, id) -> {
                       // Action for "No" button
                       dialog.cancel();
                       Toast.makeText(this, "Cancelled", Toast.LENGTH_SHORT).show();
                   });

            // 3. Get the AlertDialog from create() and then show() it
            AlertDialog alert = builder.create();
            alert.show();
        });
    }
}
