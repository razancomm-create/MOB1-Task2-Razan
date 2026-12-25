package com.example.diceroller;


import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView diceImage;
    Button rollButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        diceImage = findViewById(R.id.diceImage);
        rollButton = findViewById(R.id.rollButton);

        rollButton.setOnClickListener(v -> {
            Random random = new Random();
            int number = random.nextInt(6) + 1;

            int[] diceImages = {
                    R.drawable.dice_1,
                    R.drawable.dice_2,
                    R.drawable.dice_3,
                    R.drawable.dice_4,
                    R.drawable.dice_5,
                    R.drawable.dice_6
            };

            diceImage.setImageResource(diceImages[number - 1]);
        });
    }
}
