package com.example.exercicioaula4;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;

public class Mainactivity extends Activity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView titulo=findViewById(R.id.textViewTitulo);
        Button ingles=findViewById(R.id.buttonIngles);
        Button portugues=findViewById(R.id.buttonPortugues);
        ingles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                titulo.setText("No PEN, no gain");
            }
        });
        portugues.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                titulo.setText("Sem dor não há ganho");
            }
        });
    }
}
