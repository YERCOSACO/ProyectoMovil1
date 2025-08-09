package com.example.proyectomovil1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class productoAdapter extends RecyclerView.Adapter<productoAdapter.ProductoViewHolder> {

    private List<producto> productos;

    public productoAdapter(List<producto> productos) {
        this.productos = productos;
    }

    @NonNull
    @Override
    public ProductoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_producto, parent, false);
        return new ProductoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoViewHolder holder, int position) {
        producto currentProducto = productos.get(position);
        holder.bind(currentProducto);
    }

    @Override
    public int getItemCount() {
        return productos.size();
    }

    static class ProductoViewHolder extends RecyclerView.ViewHolder {
        private TextView textViewNombre;
        private TextView textViewPrecio;

        public ProductoViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewNombre = itemView.findViewById(R.id.tvnombre); // Asegúrate que este ID corresponda.
            textViewPrecio = itemView.findViewById(R.id.tvprecio); // Asegúrate que este ID corresponda.
        }

        public void bind(producto currentProducto) {
            textViewNombre.setText(currentProducto.getNombre());
            textViewPrecio.setText(String.valueOf(currentProducto.getPrecio()));
        }
    }
}
