package com.example.laborator_1;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
        Log.e("CICLU_VIATA"," Activitatea a fost creata!");
    }

    @Override
    protected void onStart (){
        super.onStart();
        Log.w("CICLU_VIATA"," Activitatea a pornit!");
    }

    @Override
    protected void onResume(){
        super.onResume();
        Log.d("CICLU_VIATA"," Activitatea a revenit la foreground!");
    }

    @Override
    protected void onPause(){
        super.onPause();
        Log.i("CICLU_VIATA"," Activitatea a fost pusa in background!");
    }

    @Override
    protected void onStop(){
        super.onStop();
        Log.v("CICLU_VIATA"," Activitatea a fost oprita!");
    }
}