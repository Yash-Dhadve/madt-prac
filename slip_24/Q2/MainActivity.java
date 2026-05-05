package com.lightninglabs.myapplication;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    DBHelper db;
    EditText eId, eName, eType, eColor;
    TextView tDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DBHelper(this);
        eId = findViewById(R.id.editCarId);
        eName = findViewById(R.id.editCarName);
        eType = findViewById(R.id.editCarType);
        eColor = findViewById(R.id.editCarColor);
        tDisplay = findViewById(R.id.textCarDisplay);
    }

    // Function to Add Car Details
    public void addCar(View v) {
        String idStr = eId.getText().toString().trim();
        String name = eName.getText().toString().trim();
        String type = eType.getText().toString().trim();
        String color = eColor.getText().toString().trim();

        if (idStr.isEmpty() || name.isEmpty() || type.isEmpty() || color.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int id = Integer.parseInt(idStr);
            db.insertCar(id, name, type, color);
            Toast.makeText(this, "Car Added Successfully", Toast.LENGTH_SHORT).show();
            
            // Clear inputs
            eId.setText(""); eName.setText(""); eType.setText(""); eColor.setText("");
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid numeric ID", Toast.LENGTH_SHORT).show();
        }
    }

    // Function to Show All Car Details
    public void viewCars(View v) {
        Cursor cursor = db.getAllCars();
        if (cursor.getCount() == 0) {
            tDisplay.setText("No car records found.");
            return;
        }

        StringBuilder builder = new StringBuilder();
        while (cursor.moveToNext()) {
            builder.append("ID: ").append(cursor.getInt(0)).append("\n");
            builder.append("Name: ").append(cursor.getString(1)).append("\n");
            builder.append("Type: ").append(cursor.getString(2)).append("\n");
            builder.append("Color: ").append(cursor.getString(3)).append("\n\n");
        }
        tDisplay.setText(builder.toString());
    }
}
