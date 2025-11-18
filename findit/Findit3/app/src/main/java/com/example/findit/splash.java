package com.example.findit;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class splash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash); // your splash XML layout

        // Show splash for 3 seconds then go to option page
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(splash.this, option.class);
                startActivity(intent);
                finish(); // close splash so user can’t go back
            }
        }, 3000);
    }
}
