package com.example.proyectomovil1;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

public class RecicleProductoActivity extends AppCompatActivity {
    private RecyclerView reciclearView;
    private List<producto> listaProductos;
    private productoAdapter productosAdapter;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recicle_producto);

        // Inicializar el DrawerLayout y NavigationView
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation);

        // Configurar el RecyclerView
        reciclearView = findViewById(R.id.reciclear);
        reciclearView.setLayoutManager(new LinearLayoutManager(this));
        listaProductos = new ArrayList<>();
        listaProductos.add(new producto("1", "Canela", "5gr", "20 unidades", "15 bs"));
        listaProductos.add(new producto("2", "Manzanilla", "5gr", "20 unidades", "15 bs"));
        listaProductos.add(new producto("3", "Ajo", "5gr", "20 unidades", "15 bs"));
        listaProductos.add(new producto("4", "Clavo", "5gr", "20 unidades", "15 bs"));
        productosAdapter = new productoAdapter(listaProductos);
        reciclearView.setAdapter(productosAdapter);

        // Configurar el ActionBarDrawerToggle
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Manejar la selección de elementos del menú
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                drawerLayout.closeDrawers(); // Cerrar el menú al seleccionar un elemento
                int id = menuItem.getItemId();

                // Manejar las selecciones de los elementos del menú
                if (id == R.id.xProducto) {
                    Intent intent = new Intent(RecicleProductoActivity.this, ingresoActivity.class);
                    startActivity(intent);
                } else if (id == R.id.xSplash) {
                    Intent intent = new Intent(RecicleProductoActivity.this, asplasActivity.class);
                    startActivity(intent);
                } else if (id == R.id.xIniciar) {
                    Intent intent = new Intent(RecicleProductoActivity.this, iniciarsesionActivity.class);
                    startActivity(intent);
                } else if (id == R.id.xRegistro) {
                    Intent intent = new Intent(RecicleProductoActivity.this, registroActivity.class);
                    startActivity(intent);
                } else if (id == R.id.xConfirmar) {
                    Intent intent = new Intent(RecicleProductoActivity.this, confirmarActivity.class);
                    startActivity(intent);
                }

                return true; // Indicar que el evento fue manejado
            }
        });
    }
}
