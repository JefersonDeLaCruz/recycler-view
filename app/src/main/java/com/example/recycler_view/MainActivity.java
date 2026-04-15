package com.example.recycler_view;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recycler_view.adapters.ProductoAdapter;
import com.example.recycler_view.models.Producto;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerProductos = findViewById(R.id.rvProductos);

        listaProductos = new ArrayList<>();

        listaProductos.add(new Producto(R.drawable.img, "Limpiador", 40.99));
        listaProductos.add(new Producto(R.drawable.img, "Crema Hidratante", 40.99));
        listaProductos.add(new Producto(R.drawable.img, "Oil Cleanser", 40.99));
        listaProductos.add(new Producto(R.drawable.img, "DDD", 40.99));

        recyclerProductos.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ProductoAdapter(listaProductos);

        recyclerProductos.setAdapter(adapter);


    }

    private RecyclerView recyclerProductos;
    private ArrayList<Producto> listaProductos;

    private ProductoAdapter adapter;


}