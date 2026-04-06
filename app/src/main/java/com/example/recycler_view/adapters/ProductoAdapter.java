package com.example.recycler_view.adapters;

import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoAdapterVH> {
    @NonNull
    @Override
    public ProductoAdapter.ProductoAdapterVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoAdapter.ProductoAdapterVH holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }

    public static class ProductoAdapterVH extends RecyclerView.ViewHolder {
        public ProductoAdapterVH(@NonNull View itemView) {
            super(itemView);
        }
    }
}
