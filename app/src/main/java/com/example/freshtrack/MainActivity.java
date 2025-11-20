package com.example.freshtrack;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerProducts;
    FloatingActionButton btnAdd;

    ProductAdapter adapter;
    List<ProductEntity> productList;   // <-- FIXED
    ProductDatabase database;          // <-- OK

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerProducts = findViewById(R.id.recyclerProducts);
        btnAdd = findViewById(R.id.btnAdd);

        recyclerProducts.setLayoutManager(new LinearLayoutManager(this));

        database = ProductDatabase.getInstance(this);

        loadProducts();

        btnAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddProductActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProducts(); // refresh list after adding a product
    }

    private void loadProducts() {
        productList = database.productDao().getAllProducts();  // <-- returns List<ProductEntity>

        adapter = new ProductAdapter(productList);             // <-- FIXED constructor
        recyclerProducts.setAdapter(adapter);
    }
}
