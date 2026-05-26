package com.example.stockcollegeapp.ui.add;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.stockcollegeapp.data.FakeDatabase;
import com.example.stockcollegeapp.data.Product;
import com.example.stockcollegeapp.databinding.ActivityEditProductBinding;

public class EditProductActivity extends AppCompatActivity {
    private ActivityEditProductBinding binding;
    private Product product;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEditProductBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        int productId = getIntent().getIntExtra("product_id", -1);
        product = FakeDatabase.getProductById(productId);
        if (product == null) {
            Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        binding.etName.setText(product.getName());
        binding.etDistributor.setText(product.getDistributorName());
        binding.etQuantity.setText(String.valueOf(product.getQuantity()));
        binding.etCostPrice.setText(String.valueOf(product.getCostPrice()));
        binding.etSellingPrice.setText(String.valueOf(product.getSellingPrice()));

        binding.btnUpdate.setOnClickListener(v -> {
            String name = binding.etName.getText().toString().trim();
            String distributor = binding.etDistributor.getText().toString().trim();
            String qty = binding.etQuantity.getText().toString().trim();
            String cost = binding.etCostPrice.getText().toString().trim();
            String selling = binding.etSellingPrice.getText().toString().trim();
            if (name.isEmpty() || distributor.isEmpty() || qty.isEmpty() || cost.isEmpty() || selling.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            product.setName(name);
            product.setDistributorName(distributor);
            product.setQuantity(Integer.parseInt(qty));
            product.setCostPrice(Double.parseDouble(cost));
            product.setSellingPrice(Double.parseDouble(selling));
            Toast.makeText(this, "Product updated", Toast.LENGTH_SHORT).show();
            finish();
        });

        binding.btnDelete.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Delete Product")
                .setMessage("Are you sure you want to delete this product?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    FakeDatabase.deleteProduct(product.getId());
                    Toast.makeText(this, "Product deleted", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show());
    }
}
