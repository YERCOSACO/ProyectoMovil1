package com.example.proyectomovil1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResetearClaveActivity extends AppCompatActivity {
    Button Reseteo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resetear_clave);
    Reseteo=findViewById(R.id.ReseteoBoton);
    Reseteo.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            Intent IntentSplash=new Intent(ResetearClaveActivity.this,iniciarsesionActivity.class);
            startActivity(IntentSplash);
        }
    });
    }
}