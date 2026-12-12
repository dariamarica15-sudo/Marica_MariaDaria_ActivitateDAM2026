package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ListaMagazineModa extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_magazine_moda);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ListView listView = findViewById(R.id.ListView);

        ArrayList<MagazinDeModa> listaPrimita =
                (ArrayList<MagazinDeModa>) getIntent().getSerializableExtra("listaMagazine");

        final ArrayList<MagazinDeModa> listaMagazine =
                listaPrimita != null ? listaPrimita : new ArrayList<>();

        ArrayAdapter<MagazinDeModa> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listaMagazine
        );

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            MagazinDeModa magazinSelectat = listaMagazine.get(position);

            Toast.makeText(
                    ListaMagazineModa.this,
                    magazinSelectat.toString(),
                    Toast.LENGTH_LONG
            ).show();
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            MagazinDeModa magazinSters = listaMagazine.get(position);

            listaMagazine.remove(position);
            adapter.notifyDataSetChanged();

            Toast.makeText(
                    ListaMagazineModa.this,
                    "Magazinul " + magazinSters.getNumeMagazin() + " a fost sters",
                    Toast.LENGTH_SHORT
            ).show();

            return true;
        });
    }

}