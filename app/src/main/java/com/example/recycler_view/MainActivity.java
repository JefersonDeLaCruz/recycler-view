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

    private RecyclerView rvProductos;

    private ArrayList<Producto> listaProductos;

    private ProductoAdapter adapter;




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

        rvProductos = findViewById(R.id.rvProductos);

        listaProductos = new ArrayList<>();

        listaProductos.add(new Producto(R.drawable.img, "Limpiador", 40.99));
        listaProductos.add(new Producto(R.drawable.img, "Crema Hidratante", 40.99));
        listaProductos.add(new Producto(R.drawable.img, "Oil Cleanser", 40.99));
        listaProductos.add(new Producto(R.drawable.img, "Sun Block", 40.99));


        rvProductos.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ProductoAdapter(listaProductos);

        rvProductos.setAdapter(adapter);


    }
}