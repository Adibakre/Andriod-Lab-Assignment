package com.example.temperature;

import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
import android.content.Intent;
import java.util.Locale;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText input = findViewById(R.id.celsius);
        TextView result = findViewById(R.id.result);

        findViewById(R.id.convert).setOnClickListener(v -> {
            try {
                double c = Double.parseDouble(input.getText().toString());

                // Convert Celsius to Fahrenheit.
                double f = c * 9.0 / 5.0 + 32;

                result.setText(String.format(Locale.US, "%.2f F", f));
            } catch (NumberFormatException e) {
                input.setError("Enter a valid temperature");
            }
        });
    }
}
