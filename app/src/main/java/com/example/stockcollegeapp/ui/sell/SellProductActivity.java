package com.example.stockcollegeapp.ui.sell;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.stockcollegeapp.data.FakeDatabase;
import com.example.stockcollegeapp.data.Product;
import com.example.stockcollegeapp.databinding.ActivitySellProductBinding;
import java.util.ArrayList;
import java.util.List;

public class SellProductActivity extends AppCompatActivity {
    private ActivitySellProductBinding binding;
    private final List<String> productNames = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySellProductBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        for (Product p : FakeDatabase.products) productNames.add(p.getName());
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, productNames);
        binding.spinnerProducts.setAdapter(adapter);

        binding.btnSell.setOnClickListener(v -> {
            if (FakeDatabase.products.isEmpty()) {
                Toast.makeText(this, "Add a product before selling", Toast.LENGTH_SHORT).show();
                return;
            }
            int position = binding.spinnerProducts.getSelectedItemPosition();
            if (position < 0) {
                Toast.makeText(this, "Select a product", Toast.LENGTH_SHORT).show();
                return;
            }
            Product product = FakeDatabase.products.get(position);
            String qtyText = binding.etSellQuantity.getText().toString().trim();
            if (qtyText.isEmpty()) {
                Toast.makeText(this, "Enter quantity to sell", Toast.LENGTH_SHORT).show();
                return;
            }
            int sellQty = Integer.parseInt(qtyText);
            if (sellQty > product.getQuantity()) {
                Toast.makeText(this, "Not enough stock", Toast.LENGTH_SHORT).show();
                return;
            }
            product.sell(sellQty);
            double grossAmount = sellQty * product.getSellingPrice();
            Toast.makeText(this, "Sale completed: Rs." + String.format("%.2f", grossAmount), Toast.LENGTH_SHORT).show();
            if (product.getQuantity() < 3) {
                new AlertDialog.Builder(this)
                        .setTitle("Low Stock Alert")
                        .setMessage(product.getName() + " stock is less than 3")
                        .setPositiveButton("OK", null)
                        .show();
            }
            finish();
        });
    }
}
