package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText display;
    String operator = "";
    double firstValue = 0;
    boolean isNewOp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        display = findViewById(R.id.display);
    }

    public void onNumberClick(View v) {
        if (isNewOp) display.setText("");
        isNewOp = false;
        String number = ((Button) v).getText().toString();
        display.append(number);
    }

    public void onOperatorClick(View v) {
        try {
            firstValue = Double.parseDouble(display.getText().toString());
            operator = ((Button) v).getText().toString();
            isNewOp = true;
        } catch (Exception e) {
            display.setText("Error");
        }
    }

    public void onClearClick(View v) {
        display.setText("");
        firstValue = 0;
        operator = "";
        isNewOp = true;
    }

    public void onEqualClick(View v) {
        try {
            double secondValue = Double.parseDouble(display.getText().toString());
            double result = 0;

            if (operator.equals("+")) result = firstValue + secondValue;
            else if (operator.equals("-")) result = firstValue - secondValue;
            else if (operator.equals("*")) result = firstValue * secondValue;
            else if (operator.equals("/")) {
                if (secondValue != 0) result = firstValue / secondValue;
                else {
                    display.setText("Cannot divide by 0");
                    return;
                }
            }

            display.setText(String.valueOf(result));
            isNewOp = true;
        } catch (Exception e) {
            display.setText("Error");
        }
    }
}
