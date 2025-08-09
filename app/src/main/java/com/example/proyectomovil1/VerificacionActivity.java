package com.example.proyectomovil1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class VerificacionActivity extends AppCompatActivity {
    Button Verificacion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verificacion);
    Verificacion=findViewById(R.id.VerificacionBoton);
    Verificacion.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            Intent IntentSplash=new Intent(VerificacionActivity.this,ResetearClaveActivity.class);
            startActivity(IntentSplash);
        }
    });
    }
}