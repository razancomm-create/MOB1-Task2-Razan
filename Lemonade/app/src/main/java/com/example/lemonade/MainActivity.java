package com.example.lemonade;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView lemonImage;
    private TextView instructionText;

    private int currentStep = 1;
    private int squeezeCount = 0;
    private int requiredSqueezes = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lemonImage = findViewById(R.id.lemonImage);
        instructionText = findViewById(R.id.instructionText);

        lemonImage.setOnClickListener(v -> {
            if (currentStep == 1) {
                pickLemon();
            } else if (currentStep == 2) {
                squeezeLemon();
            } else if (currentStep == 3) {
                drinkLemonade();
            } else {
                restart();
            }
        });
    }

    private void pickLemon() {
        currentStep = 2;
        squeezeCount = 0;
        requiredSqueezes = new Random().nextInt(3) + 2;

        lemonImage.setImageResource(R.drawable.lemon_squeeze);
        instructionText.setText("Keep tapping the lemon to squeeze it!");
    }

    private void squeezeLemon() {
        squeezeCount++;

        if (squeezeCount >= requiredSqueezes) {
            currentStep = 3;
            lemonImage.setImageResource(R.drawable.lemon_drink);
            instructionText.setText("Tap the lemonade to drink it!");
        } else {
            instructionText.setText("Keep squeezing! " +
                    (requiredSqueezes - squeezeCount) + " taps left.");
        }
    }

    private void drinkLemonade() {
        currentStep = 4;
        lemonImage.setImageResource(R.drawable.lemon_restart);
        instructionText.setText("All done! Tap the empty glass to start again.");
    }

    private void restart() {
        currentStep = 1;
        lemonImage.setImageResource(R.drawable.lemon_tree);
        instructionText.setText("Tap the lemon tree to select a lemon");
    }
}