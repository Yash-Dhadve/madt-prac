package com.lightninglabs.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        showMessage("onCreate called");
    }

    @Override
    protected void onStart() {
        super.onStart();
        showMessage("onStart called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        showMessage("onResume called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        showMessage("onPause called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        showMessage("onStop called");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        showMessage("onRestart called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        showMessage("onDestroy called");
    }

    private void showMessage(String msg) {
        Log.d("Lifecycle", msg);
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
