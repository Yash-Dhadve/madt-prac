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
    EditText eId, eName, eDept, eCity;
    TextView tDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DBHelper(this);
        eId = findViewById(R.id.editId);
        eName = findViewById(R.id.editName);
        eDept = findViewById(R.id.editDept);
        eCity = findViewById(R.id.editCity);
        tDisplay = findViewById(R.id.textDisplay);
    }

    public void addProject(View v) {
        String idStr = eId.getText().toString().trim();
        String name = eName.getText().toString().trim();
        String dept = eDept.getText().toString().trim();
        String city = eCity.getText().toString().trim();

        // Check if any field is empty
        if (idStr.isEmpty() || name.isEmpty() || dept.isEmpty() || city.isEmpty()) {
            Toast.makeText(this, "All fields are necessary", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int id = Integer.parseInt(idStr);
            db.insertProject(id, name, dept, city);
            Toast.makeText(this, "Project Added Successfully", Toast.LENGTH_SHORT).show();
            
            // Clear inputs
            eId.setText(""); eName.setText(""); eDept.setText(""); eCity.setText("");
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter a valid numeric ID", Toast.LENGTH_SHORT).show();
        }
    }

    public void viewProjects(View v) {
        Cursor cursor = db.getAllProjects();
        if (cursor.getCount() == 0) {
            tDisplay.setText("No records found");
            return;
        }

        StringBuilder builder = new StringBuilder();
        while (cursor.moveToNext()) {
            builder.append("ID: ").append(cursor.getInt(0)).append("\n");
            builder.append("Name: ").append(cursor.getString(1)).append("\n");
            builder.append("Dept: ").append(cursor.getString(2)).append("\n");
            builder.append("City: ").append(cursor.getString(3)).append("\n\n");
        }
        tDisplay.setText(builder.toString());
    }
}
