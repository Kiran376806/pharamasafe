package com.example.pharmasafe;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


        ImageView logo;
        TextView appName;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            logo = findViewById(R.id.logo);
            appName = findViewById(R.id.appName);

            // Load animation
            Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
            logo.startAnimation(fadeIn);
            appName.startAnimation(fadeIn);

            // Delay and move to LoginActivity
            new Handler().postDelayed(() -> {
                startActivity(new Intent(MainActivity.this, login.class));
                finish();
            }, 2500); // 2.5 seconds
        }
    }
