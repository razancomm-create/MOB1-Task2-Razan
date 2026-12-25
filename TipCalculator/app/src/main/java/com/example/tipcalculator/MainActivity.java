
package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText billAmount, tipPercent;
    Switch roundUpSwitch;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        billAmount = findViewById(R.id.billAmount);
        tipPercent = findViewById(R.id.tipPercent);
        roundUpSwitch = findViewById(R.id.roundUpSwitch);
        resultText = findViewById(R.id.resultText);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        billAmount.addTextChangedListener(watcher);
        tipPercent.addTextChangedListener(watcher);

        roundUpSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());
    }

    private void calculateTip() {
        String billText = billAmount.getText().toString().trim();
        String percentText = tipPercent.getText().toString().trim();

        if (billText.isEmpty() || percentText.isEmpty()) {
            resultText.setText("Tip Amount: $0.00");
            return;
        }

        try {
            double bill = Double.parseDouble(billText);
            double percent = Double.parseDouble(percentText);

            double tip = bill * percent / 100;

            if (roundUpSwitch.isChecked()) {
                tip = Math.ceil(tip);
            }

            resultText.setText(String.format(Locale.US,
                    "Tip Amount: $%.2f", tip));

        } catch (NumberFormatException e) {
            resultText.setText("Tip Amount: $0.00");
        }
    }
}
