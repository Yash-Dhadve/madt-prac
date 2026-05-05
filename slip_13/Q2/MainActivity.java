package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etInput, etSearch;
    Button btnInsert;
    ListView listView;
    ArrayList<String> itemList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etInput = findViewById(R.id.etInput);
        etSearch = findViewById(R.id.etSearch);
        btnInsert = findViewById(R.id.btnInsert);
        listView = findViewById(R.id.listView);

        itemList = new ArrayList<>();
        itemList.add("Apple");
        itemList.add("Banana");
        itemList.add("Cherry");

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, itemList);
        listView.setAdapter(adapter);

        // 1. INSERT OPERATION
        btnInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String item = etInput.getText().toString().trim();
                if (!item.isEmpty()) {
                    adapter.add(item); // Use adapter.add() to keep filter in sync
                    etInput.setText("");
                    Toast.makeText(MainActivity.this, "Inserted: " + item, Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 2. DELETE OPERATION (Long Click)
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                // Use adapter.getItem() instead of itemList.get() to support filtered lists
                String removedItem = adapter.getItem(position);
                adapter.remove(removedItem); // This removes from the underlying list too
                Toast.makeText(MainActivity.this, "Deleted: " + removedItem, Toast.LENGTH_SHORT).show();
                return true;
            }
        });

        // 3. SEARCH OPERATION (Real-time)
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
}
