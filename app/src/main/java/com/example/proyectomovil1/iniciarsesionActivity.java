package com.example.proyectomovil1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class iniciarsesionActivity extends AppCompatActivity {
    Button btnIngresar;
    Button btnRegistrar;
    TextView Olvido;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_iniciarsesion);
        btnRegistrar=findViewById(R.id.registro);
        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent IntentSplash=new Intent(iniciarsesionActivity.this,registroActivity.class);
                startActivity(IntentSplash);
            }
        });
        btnIngresar=findViewById(R.id.ingresar);
        btnIngresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent IntentSplash=new Intent(iniciarsesionActivity.this,RecicleProductoActivity.class);
                startActivity(IntentSplash);
            }
        });
        Olvido=findViewById(R.id.tvolvido);
        Olvido.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent IntentSplash=new Intent(iniciarsesionActivity.this,VerificacionActivity.class);
                startActivity(IntentSplash);
            }
        });
    }
}