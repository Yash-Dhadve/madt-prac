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
    EditText etId, etName, etAddr, etPh;
    Button btnInsert, btnShow;
    TextView tvDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);
        etId = findViewById(R.id.etId);
        etName = findViewById(R.id.etName);
        etAddr = findViewById(R.id.etAddr);
        etPh = findViewById(R.id.etPh);
        btnInsert = findViewById(R.id.btnInsert);
        btnShow = findViewById(R.id.btnShow);
        tvDisplay = findViewById(R.id.tvDisplay);

        btnInsert.setOnClickListener(v -> {
            String id = etId.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String addr = etAddr.getText().toString().trim();
            String ph = etPh.getText().toString().trim();

            if (id.isEmpty() || name.isEmpty() || addr.isEmpty() || ph.isEmpty()) {
                Toast.makeText(this, "All fields are compulsory", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean isInserted = db.insertData(id, name, addr, ph);
            if (isInserted) {
                Toast.makeText(this, "Inserted", Toast.LENGTH_SHORT).show();
                etId.setText(""); etName.setText(""); etAddr.setText(""); etPh.setText("");
            } else {
                Toast.makeText(this, "Error", Toast.LENGTH_SHORT).show();
            }
        });

        btnShow.setOnClickListener(v -> {
            Cursor res = db.getAllData();
            if (res.getCount() == 0) {
                tvDisplay.setText("No Records");
                return;
            }
            StringBuilder buffer = new StringBuilder();
            while (res.moveToNext()) {
                buffer.append("ID: ").append(res.getString(0)).append("\n");
                buffer.append("Name: ").append(res.getString(1)).append("\n");
                buffer.append("Addr: ").append(res.getString(2)).append("\n");
                buffer.append("Ph: ").append(res.getString(3)).append("\n\n");
            }
            tvDisplay.setText(buffer.toString());
        });
    }
}
