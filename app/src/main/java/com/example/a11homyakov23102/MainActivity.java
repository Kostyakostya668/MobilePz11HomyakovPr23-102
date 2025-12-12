package com.example.a11homyakov23102;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView skyView, grassView, moonView, sunView;
    private Button toggleButton;
    private boolean isDay = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        skyView = findViewById(R.id.sky_night);
        grassView = findViewById(R.id.grass_night);
        moonView = findViewById(R.id.moon);
        sunView = findViewById(R.id.sun);
        toggleButton = findViewById(R.id.buttonLaunch);

        Animation sunRise = AnimationUtils.loadAnimation(this, R.anim.sun_rise);
        Animation sunSet = AnimationUtils.loadAnimation(this, R.anim.sun_set);
        Animation moonRise = AnimationUtils.loadAnimation(this, R.anim.moon_rise);
        Animation moonSet = AnimationUtils.loadAnimation(this, R.anim.moon_set);

        toggleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isDay) {
                    moonView.startAnimation(moonSet);
                    moonView.postDelayed(() -> moonView.setVisibility(View.GONE), 2000);

                    sunView.setVisibility(View.VISIBLE);
                    sunView.startAnimation(sunRise);

                    skyView.setImageResource(R.drawable.sky_day);
                    grassView.setImageResource(R.drawable.grass_day);

                    toggleButton.setText("Вернуть ночь");
                    isDay = true;

                } else {
                    sunView.startAnimation(sunSet);
                    sunView.postDelayed(() -> sunView.setVisibility(View.GONE), 2000);

                    moonView.setVisibility(View.VISIBLE);
                    moonView.startAnimation(moonRise);

                    skyView.setImageResource(R.drawable.sky_night);
                    grassView.setImageResource(R.drawable.grass_night);

                    toggleButton.setText("Сделать день");
                    isDay = false;
                }
            }
        });
    }
}