package com.lightninglabs.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText editTo, editSub, editMsg;
    TextView txtPath;
    Button btnPick, btnSend;
    Uri attachmentUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTo = findViewById(R.id.editTo);
        editSub = findViewById(R.id.editSubject);
        editMsg = findViewById(R.id.editMessage);
        txtPath = findViewById(R.id.txtFilePath);
        btnPick = findViewById(R.id.btnPick);
        btnSend = findViewById(R.id.btnSend);

        // Pick File Button Click
        btnPick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
                intent.setType("*/*"); // All file types
                startActivityForResult(intent, 1);
            }
        });

        // Send Email Button Click
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendEmail();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            attachmentUri = data.getData();
            txtPath.setText("Attached: " + attachmentUri.getPath());
        }
    }

    private void sendEmail() {
        String to = editTo.getText().toString();
        String sub = editSub.getText().toString();
        String msg = editMsg.getText().toString();

        Intent emailIntent = new Intent(Intent.ACTION_SEND);
        emailIntent.setType("vnd.android.cursor.dir/email");
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{to});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, sub);
        emailIntent.putExtra(Intent.EXTRA_TEXT, msg);

        if (attachmentUri != null) {
            emailIntent.putExtra(Intent.EXTRA_STREAM, attachmentUri);
            // Grant permission to read the URI
            emailIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        }

        try {
            startActivity(Intent.createChooser(emailIntent, "Choose Email App:"));
        } catch (Exception e) {
            Toast.makeText(this, "No Email App Found", Toast.LENGTH_SHORT).show();
        }
    }
}
