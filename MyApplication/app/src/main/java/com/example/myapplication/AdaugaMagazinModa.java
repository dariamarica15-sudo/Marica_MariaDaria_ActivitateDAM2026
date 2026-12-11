package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaMagazinModa extends AppCompatActivity {

    private Spinner spCategorie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adauga_magazin_moda);

        spCategorie = findViewById(R.id.spCategorie);

        String[] categorii = {
                "Haine",
                "Incaltaminte",
                "Accesorii"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categorii
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spCategorie.setAdapter(adapter);

        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        btnSalveaza.setOnClickListener(v -> culegeDate());
    }

    private void culegeDate() {

        EditText etNume = findViewById(R.id.etNumeMagazin);
        EditText etLocatie = findViewById(R.id.etLocatie);


        CheckBox cbReducerI = findViewById(R.id.cbReducerI);
        RadioGroup rgTip = findViewById(R.id.rgTipMagazin);
        RatingBar ratingBar = findViewById(R.id.ratingBar);
        Switch swLivrare = findViewById(R.id.swActiv);

        String nume = etNume.getText().toString().trim();
        String locatie = etLocatie.getText().toString().trim();


        if (nume.isEmpty() || locatie.isEmpty()) {
            Toast.makeText(this, "Completati toate campurile",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (rgTip.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Selectati tipul magazinului",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        boolean reduceri = cbReducerI.isChecked();
        boolean online = rgTip.getCheckedRadioButtonId() == R.id.rbOnline;
        boolean livrareDisponibila = swLivrare.isChecked();

        String categorie = spCategorie.getSelectedItem().toString();
        float rating = ratingBar.getRating();

        MagazinDeModa magazin = new MagazinDeModa(
                nume,
                locatie,
                reduceri,
                online,
                categorie,
                rating,
                livrareDisponibila
        );

        Intent intent = new Intent();

        Bundle bundle = new Bundle();
        bundle.putSerializable("magazin", magazin);

        intent.putExtras(bundle);

        setResult(RESULT_OK, intent);
        finish();
    }
}