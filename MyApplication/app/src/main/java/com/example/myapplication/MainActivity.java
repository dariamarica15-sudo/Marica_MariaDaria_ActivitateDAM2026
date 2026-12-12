package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ActivityResultLauncher<Intent> launcher;
    private ArrayList<MagazinDeModa> listaMagazine = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {

                        Bundle bundle = result.getData().getExtras();

                        if (bundle != null) {
                            MagazinDeModa magazin =
                                    (MagazinDeModa) bundle.getSerializable("magazin");

                            if (magazin != null) {
                                listaMagazine.add(magazin);

//                                Toast.makeText(this, magazin.toString(),
//                                        Toast.LENGTH_LONG).show();

                                Intent intentLista = new Intent(
                                        MainActivity.this,
                                        ListaMagazineModa.class
                                );
                                intentLista.putExtra("listaMagazine", listaMagazine);
                                startActivity(intentLista);
                            }
                        }
                    }
                }
        );

        Button btnAdauga = findViewById(R.id.btnAdauga);
        Button btnLista = findViewById(R.id.btnLista);

        btnAdauga.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdaugaMagazinModa.class);
            launcher.launch(intent);
        });

        btnLista.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListaMagazineModa.class);
            intent.putExtra("listaMagazine", listaMagazine);
            startActivity(intent);
        });
    }
}
