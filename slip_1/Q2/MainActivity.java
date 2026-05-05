package com.lightninglabs.myapplication;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    DatabaseHelper db;
    EditText etRoll, etName, etAddr, etPer;
    Button btnInsert, btnShow;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);
        etRoll = findViewById(R.id.etRoll);
        etName = findViewById(R.id.etName);
        etAddr = findViewById(R.id.etAddr);
        etPer = findViewById(R.id.etPer);
        btnInsert = findViewById(R.id.btnInsert);
        btnShow = findViewById(R.id.btnShow);
        tvResult = findViewById(R.id.tvResult);

        btnInsert.setOnClickListener(v -> {
            boolean isInserted = db.insertData(etRoll.getText().toString(),
                    etName.getText().toString(), etAddr.getText().toString(),
                    etPer.getText().toString());
            if (isInserted) Toast.makeText(this, "Inserted", Toast.LENGTH_SHORT).show();
            else Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();
        });

        btnShow.setOnClickListener(v -> {
            Cursor res = db.getAllData();
            if (res.getCount() == 0) {
                tvResult.setText("No Records Found");
                return;
            }
            StringBuilder buffer = new StringBuilder();
            while (res.moveToNext()) {
                buffer.append("Roll: ").append(res.getString(0)).append("\n");
                buffer.append("Name: ").append(res.getString(1)).append("\n");
                buffer.append("Addr: ").append(res.getString(2)).append("\n");
                buffer.append("Per: ").append(res.getString(3)).append("\n\n");
            }
            tvResult.setText(buffer.toString());
        });
    }
}
