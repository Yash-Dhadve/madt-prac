package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    ImageView imageView;
    boolean isFirstImage = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        imageView = findViewById(R.id.image_view);
    }

    public void changeImage(View v) {
        if (isFirstImage) {
            // Change to second image
            imageView.setImageResource(R.drawable.ic_launcher_foreground);
            isFirstImage = false;
        } else {
            // Change back to first image
            imageView.setImageResource(R.drawable.ic_launcher_background);
            isFirstImage = true;
        }
    }
}
