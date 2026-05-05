package com.lightninglabs.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    LinearLayout layout;
    TextView textView;
    float fontSize = 20;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        layout = findViewById(R.id.main_layout);
        textView = findViewById(R.id.text_view);
    }

    boolean isYellow = false;

    // Function to change screen color
    public void changeColor(View v) {
        if (isYellow) {
            layout.setBackgroundColor(Color.WHITE);
            isYellow = false;
        } else {
            layout.setBackgroundColor(Color.YELLOW);
            isYellow = true;
        }
    }

    // Function to change font size
    // Increase font size
    public void increaseFontSize(View v) {
        fontSize += 5;
        textView.setTextSize(fontSize);
    }

    // Decrease font size
    public void decreaseFontSize(View v) {
        if (fontSize > 10) { // Check to prevent text from disappearing
            fontSize -= 5;
            textView.setTextSize(fontSize);
        }
    }
}
