package com.example.laborator_1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Activity2 extends AppCompatActivity {
        static final int REQUEST_CODE = 1;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_2);

            Button button = findViewById(R.id.button);

            button.setOnClickListener(v -> {

                Intent intent = new Intent(Activity2.this, Activity3.class);

                Bundle bundle = new Bundle();
                bundle.putString("mesaj", "Salut!");
                bundle.putInt("numar1", 10);
                bundle.putInt("numar2", 20);

                intent.putExtras(bundle);

                startActivityForResult(intent, REQUEST_CODE);
            });
        }

        @Override
        protected void onActivityResult(int requestCode, int resultCode, Intent data) {
            super.onActivityResult(requestCode, resultCode, data);

            if (requestCode == REQUEST_CODE && resultCode == RESULT_OK && data != null) {

                Bundle bundle = data.getExtras();

                String mesaj = bundle.getString("mesajFinal");
                int suma = bundle.getInt("suma");

                Toast.makeText(this,
                        mesaj + "\nSuma numerelor: " + suma,
                        Toast.LENGTH_LONG).show();
            }
        }
    }
