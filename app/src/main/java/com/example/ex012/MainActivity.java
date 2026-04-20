package com.example.ex012;

import static com.example.ex012.R.id.layout;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ToggleButton tb;
    Button btn;
    Switch switch1;
    LinearLayout layout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tb = findViewById(R.id.tb);
        switch1 = findViewById(R.id.switch1);
        layout = findViewById(R.id.layout);
    }

    public void clicked(View view) {
        if (switch1.isChecked() == true && tb.isChecked() == true) {
            layout.setBackgroundColor(Color.BLUE);
        }
        else if (switch1.isChecked() == true && tb.isChecked() == false) {
            layout.setBackgroundColor(Color.YELLOW);
        }
        else if (switch1.isChecked() == false && tb.isChecked() == true) {
            layout.setBackgroundColor(Color.RED);
        }
        else {
            layout.setBackgroundColor(Color.GREEN);
        }
    }
}