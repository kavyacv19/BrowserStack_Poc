package com.example.simpleapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView helloText = findViewById(R.id.helloText);
        EditText nameInput = findViewById(R.id.nameInput);
        Button greetButton = findViewById(R.id.greetButton);
        Button resetButton = findViewById(R.id.resetButton);

        greetButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            if (name.isEmpty()) {
                helloText.setText("Please enter a name!");
            } else {
                helloText.setText("Welcome, " + name + "!");
            }
        });

        resetButton.setOnClickListener(v -> {
            nameInput.setText("");
            helloText.setText("Hello from Toondemy!");
        });
    }
}
