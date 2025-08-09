package com.example.proyectomovil1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class registroActivity extends AppCompatActivity {
    Button btnConfirmar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);
        btnConfirmar=findViewById(R.id.buttonConfirmar);
        btnConfirmar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent IntentSplash=new Intent(registroActivity.this,confirmarActivity.class);
                startActivity(IntentSplash);
            }
        });
    }
}