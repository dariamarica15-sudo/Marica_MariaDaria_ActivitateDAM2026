package com.example.laborator_1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Activity3 extends AppCompatActivity {

    int suma;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_3);

        Bundle bundle = getIntent().getExtras();

        if (bundle != null) {
            String mesaj = bundle.getString("mesaj");
            int numar1 = bundle.getInt("numar1");
            int numar2 = bundle.getInt("numar2");

            suma = numar1 + numar2;

            Toast.makeText(this,
                    mesaj + "\nNumarul 1: " + numar1 + "\nNumarul 2: " + numar2,
                    Toast.LENGTH_LONG).show();
        }

        Button buttonInapoi = findViewById(R.id.buttonInapoi);

        buttonInapoi.setOnClickListener(v -> {

            Intent intent = new Intent();

            Bundle rezultat = new Bundle();
            rezultat.putString("mesajFinal", "Am terminat calculul!");
            rezultat.putInt("suma", suma);

            intent.putExtras(rezultat);

            setResult(RESULT_OK, intent);
            finish();
        });
    }
}