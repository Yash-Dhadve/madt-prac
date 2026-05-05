package com.lightninglabs.myapplication;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName;
    CheckBox cbBold, cbItalic, cbUnderline;
    RadioGroup rgColor;
    Button btnShow, btnClear, btnExit;
    TextView tvLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        cbBold = findViewById(R.id.cbBold);
        cbItalic = findViewById(R.id.cbItalic);
        cbUnderline = findViewById(R.id.cbUnderline);
        rgColor = findViewById(R.id.rgColor);
        btnShow = findViewById(R.id.btnShow);
        btnClear = findViewById(R.id.btnClear);
        btnExit = findViewById(R.id.btnExit);
        tvLabel = findViewById(R.id.tvLabel);

        btnShow.setOnClickListener(v -> {
            String name = etName.getText().toString();
            if (!name.isEmpty()) {
                tvLabel.setText("Hello " + name);
                applyFormatting();
            }
        });

        btnClear.setOnClickListener(v -> {
            etName.setText("");
            tvLabel.setText("");
            cbBold.setChecked(false);
            cbItalic.setChecked(false);
            cbUnderline.setChecked(false);
            rgColor.clearCheck();
            tvLabel.setTypeface(null, Typeface.NORMAL);
            tvLabel.setPaintFlags(tvLabel.getPaintFlags() & (~Paint.UNDERLINE_TEXT_FLAG));
            tvLabel.setTextColor(Color.BLACK);
        });

        btnExit.setOnClickListener(v -> finish());

        // Apply style immediately on selection
        cbBold.setOnCheckedChangeListener((b, isChecked) -> applyFormatting());
        cbItalic.setOnCheckedChangeListener((b, isChecked) -> applyFormatting());
        cbUnderline.setOnCheckedChangeListener((b, isChecked) -> applyFormatting());
        rgColor.setOnCheckedChangeListener((g, id) -> applyFormatting());
    }

    private void applyFormatting() {
        int style = Typeface.NORMAL;
        if (cbBold.isChecked() && cbItalic.isChecked()) style = Typeface.BOLD_ITALIC;
        else if (cbBold.isChecked()) style = Typeface.BOLD;
        else if (cbItalic.isChecked()) style = Typeface.ITALIC;
        tvLabel.setTypeface(null, style);

        if (cbUnderline.isChecked()) 
            tvLabel.setPaintFlags(tvLabel.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
        else 
            tvLabel.setPaintFlags(tvLabel.getPaintFlags() & (~Paint.UNDERLINE_TEXT_FLAG));

        int id = rgColor.getCheckedRadioButtonId();
        if (id == R.id.rbRed) tvLabel.setTextColor(Color.RED);
        else if (id == R.id.rbBlue) tvLabel.setTextColor(Color.BLUE);
        else if (id == R.id.rbGreen) tvLabel.setTextColor(Color.GREEN);
    }
}
