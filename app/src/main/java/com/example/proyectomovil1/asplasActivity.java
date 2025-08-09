package com.example.proyectomovil1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class asplasActivity extends AppCompatActivity {
    Button BtnIngresar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asplas);
        BtnIngresar=findViewById(R.id.splash);
        BtnIngresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent IntentSplash=new Intent(asplasActivity.this,iniciarsesionActivity.class);
                startActivity(IntentSplash);
            }
        });
    }
}