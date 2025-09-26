package com.example.cyklzycia_apki;

import android.os.Bundle;
import android.os.PersistableBundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView textViewPunkty;
    private ImageButton imageButtonGora;
    private ImageButton imageButtonDol;
    private  int punkty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        imageButtonDol = findViewById(R.id.imageButton3);
        imageButtonGora = findViewById(R.id.imageButton);
        textViewPunkty = findViewById(R.id.textViewPunkty);
        Log.i("CZAS_ZYCIA", "Wywolana onCreate");
        if(savedInstanceState != null){
            punkty = savedInstanceState.getInt("PUNKTY");
            textViewPunkty.setText(String.valueOf(punkty));
        }
        imageButtonGora.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        punkty++;
                        textViewPunkty.setText(String.valueOf(punkty));
                    }
                }
        );
        imageButtonDol.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        punkty--;
                        textViewPunkty.setText(String.valueOf(punkty));
                    }
                }
        );
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.i("CZAS_ZYCIA", "Wywolana onSaveInstanceCreate");
        outState.putInt("PUNKTY", punkty);
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i("CZAS_ZYCIA", "Wywolana onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i("CZAS_ZYCIA", "Wywolana onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i("CZAS_ZYCIA", "Wywolana onDestroy");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i("CZAS_ZYCIA", "Wywolana onPause");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("CZAS_ZYCIA", "Wywolana onResume");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i("CZAS_ZYCIA", "Wywolana onStart");
    }
}