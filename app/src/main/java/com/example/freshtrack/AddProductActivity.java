package com.example.freshtrack;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddProductActivity extends AppCompatActivity {

    EditText editName, editManufactureDate, editExpiryDate, editQuantity;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        editName = findViewById(R.id.editName);
        editManufactureDate = findViewById(R.id.editManufactureDate);
        editExpiryDate = findViewById(R.id.editExpiryDate);
        editQuantity = findViewById(R.id.editQuantity);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> saveProduct());
    }

    private void saveProduct() {
        String name = editName.getText().toString().trim();
        String mfd = editManufactureDate.getText().toString().trim();
        String exp = editExpiryDate.getText().toString().trim();
        String qtyStr = editQuantity.getText().toString().trim();

        if (name.isEmpty() || mfd.isEmpty() || exp.isEmpty() || qtyStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int quantity = Integer.parseInt(qtyStr);

        ProductEntity product = new ProductEntity(name, mfd, exp, quantity);

        ProductDatabase db = ProductDatabase.getInstance(this);

        db.productDao().insertProduct(product);

        Toast.makeText(this, "Product Saved!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
