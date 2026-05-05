package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText etItem;
    private Spinner spinner;
    private ArrayList<String> itemList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etItem = findViewById(R.id.etItem);
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnRemove = findViewById(R.id.btnRemove);
        spinner = findViewById(R.id.spinner);

        itemList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, itemList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String item = etItem.getText().toString().trim();
            if (!item.isEmpty()) {
                itemList.add(item);
                adapter.notifyDataSetChanged();
                etItem.setText("");
                Toast.makeText(MainActivity.this, "Added: " + item, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "Enter an item", Toast.LENGTH_SHORT).show();
            }
        });

        btnRemove.setOnClickListener(v -> {
            if (!itemList.isEmpty()) {
                String removedItem = (String) spinner.getSelectedItem();
                itemList.remove(removedItem);
                adapter.notifyDataSetChanged();
                Toast.makeText(MainActivity.this, "Removed: " + removedItem, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "Spinner is empty", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
