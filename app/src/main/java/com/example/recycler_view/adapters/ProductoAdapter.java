package com.example.recycler_view.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recycler_view.R;
import com.example.recycler_view.models.Producto;

import java.util.ArrayList;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoAdapterVH> {

    private final ArrayList<Producto> listaProducto;

    public ProductoAdapter(ArrayList<Producto> listaProducto) {
        this.listaProducto = listaProducto;
    }


    @NonNull
    @Override
    public ProductoAdapter.ProductoAdapterVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layout, parent, false);

        return new ProductoAdapterVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoAdapter.ProductoAdapterVH holder, int position) {
        Producto producto = listaProducto.get(position);

        holder.imagen.setImageResource(producto.getImagen());

        holder.nombre.setText(producto.getNombre());

        holder.precio.setText(String.valueOf(producto.getPrecio()));


    }

    @Override
    public int getItemCount() {
        return listaProducto.size();
    }

    public static class ProductoAdapterVH extends RecyclerView.ViewHolder {

        //creamos las referencias de las views.


        private ImageView imagen;
        private TextView nombre;
        private TextView precio;

        private ImageButton addToCart;
        public ProductoAdapterVH(@NonNull View itemView) {

            super(itemView);
            this.imagen = itemView.findViewById(R.id.ivImagen);
            this.nombre = itemView.findViewById(R.id.tvNombre);
            this.precio = itemView.findViewById(R.id.tvPrecio);
            this.addToCart = itemView.findViewById(R.id.ibCarrito);


        }
    }
}
