package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.ViewSwitcher;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    ImageSwitcher imgSwitcher;
    Button btnPrev, btnNext;

    // Array of images
    int[] images = {R.drawable.ic_launcher_background, R.mipmap.ic_launcher_round};
    int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imgSwitcher = findViewById(R.id.imageSwitcher);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);

        // Set the ViewFactory using a lambda
        imgSwitcher.setFactory(() -> {
            ImageView imageView = new ImageView(getApplicationContext());
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            return imageView;
        });

        imgSwitcher.setImageResource(images[index]);

        btnNext.setOnClickListener(v -> {
            index = (index + 1) % images.length;
            imgSwitcher.setImageResource(images[index]);
        });

        btnPrev.setOnClickListener(v -> {
            index = (index - 1 + images.length) % images.length;
            imgSwitcher.setImageResource(images[index]);
        });
    }
}
