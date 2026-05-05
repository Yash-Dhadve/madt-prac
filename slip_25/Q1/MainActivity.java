package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText editPhone, editMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        editPhone = findViewById(R.id.editPhone);
        editMessage = findViewById(R.id.editSmsMessage);
    }

    // Function to Send SMS
    public void sendSms(View v) {
        String phone = editPhone.getText().toString();
        String message = editMessage.getText().toString();

        if (phone.isEmpty() || message.isEmpty()) {
            Toast.makeText(this, "Please enter phone and message", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            // Get default SmsManager
            SmsManager smsManager = SmsManager.getDefault();
            // Send text message
            smsManager.sendTextMessage(phone, null, message, null, null);
            
            Toast.makeText(this, "SMS Sent Successfully", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "SMS failed to send", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }
}
