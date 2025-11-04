package com.example.aswitch;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Switch;

public class MainActivity extends AppCompatActivity {

    Switch switch1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        switch1 = findViewById(R.id.switch1);

        SharedPreferences prefs = getSharedPreferences("ustawienia", MODE_PRIVATE);
        boolean isChecked = prefs.getBoolean("switch_state", false);

        switch1.setChecked(isChecked);
    }

    @Override
    protected void onStop() {
        super.onStop();

        SharedPreferences prefs = getSharedPreferences("ustawienia", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean("switch_state", switch1.isChecked());
        editor.apply();
    }
}
