package com.example.recycler_view.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recycler_view.R;
import com.example.recycler_view.models.Producto;

import java.util.ArrayList;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoAdapterVH> {

    private final ArrayList<Producto> listaProductos;

    public ProductoAdapter(ArrayList<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    @NonNull
    @Override
    public ProductoAdapter.ProductoAdapterVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layout, parent, false);


        return new ProductoAdapterVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoAdapter.ProductoAdapterVH holder, int position) {

        Producto producto = listaProductos.get(position);

        holder.nombre.setText(producto.getNombre());

        holder.precio.setText(String.valueOf(producto.getPrecio()));

        holder.imagen.setImageResource(producto.getImagen());
    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    public static class ProductoAdapterVH extends RecyclerView.ViewHolder {

        private TextView nombre;
        private TextView precio;

        private ImageView imagen;


        public ProductoAdapterVH(@NonNull View itemView) {
            super(itemView);
            this.nombre = itemView.findViewById(R.id.tvNombre);
            this.precio = itemView.findViewById(R.id.tvPrecio);
            this.imagen = itemView.findViewById(R.id.ivImagen);

        }
    }
}
