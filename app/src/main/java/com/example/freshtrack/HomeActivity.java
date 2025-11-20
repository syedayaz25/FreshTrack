package com.example.freshtrack;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.List;

public class HomeActivity extends AppCompatActivity {

    RecyclerView recyclerProducts;
    ProductAdapter adapter;
    List<ProductEntity> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        recyclerProducts = findViewById(R.id.recyclerProducts);
        recyclerProducts.setLayoutManager(new LinearLayoutManager(this));

        loadProducts();
    }

    private void loadProducts() {
        ProductDatabase db = ProductDatabase.getInstance(this);

        productList = db.productDao().getAllProducts();

        adapter = new ProductAdapter(productList);
        recyclerProducts.setAdapter(adapter);
    }
}
