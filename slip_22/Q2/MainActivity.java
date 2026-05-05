package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText editNum, editAns;
    RadioGroup radioGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editNum = findViewById(R.id.editNum);
        editAns = findViewById(R.id.editAns);
        radioGroup = findViewById(R.id.radioGroup);
    }

    public void performOperation(View v) {
        String input = editNum.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, "Enter a number", Toast.LENGTH_SHORT).show();
            return;
        }

        int num = Integer.parseInt(input);
        int checkedId = radioGroup.getCheckedRadioButtonId();

        if (checkedId == R.id.rbOddEven) {
            if (num % 2 == 0) editAns.setText("No is Even");
            else editAns.setText("No is Odd");
        } 
        else if (checkedId == R.id.rbPosNeg) {
            if (num > 0) editAns.setText("No is Positive");
            else if (num < 0) editAns.setText("No is Negative");
            else editAns.setText("No is Zero");
        } 
        else if (checkedId == R.id.rbSquare) {
            int res = num * num;
            editAns.setText("Square is " + res);
        } 
        else {
            Toast.makeText(this, "Select an operation", Toast.LENGTH_SHORT).show();
        }
    }
}
