package com.example.stockcollegeapp.ui.add;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.stockcollegeapp.data.FakeDatabase;
import com.example.stockcollegeapp.databinding.ActivityAddProductBinding;

public class AddProductActivity extends AppCompatActivity {
    private ActivityAddProductBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddProductBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnSave.setOnClickListener(v -> {
            String name = binding.etName.getText().toString().trim();
            String distributor = binding.etDistributor.getText().toString().trim();
            String qtyText = binding.etQuantity.getText().toString().trim();
            String costText = binding.etCostPrice.getText().toString().trim();
            String sellingText = binding.etSellingPrice.getText().toString().trim();
            if (name.isEmpty() || distributor.isEmpty() || qtyText.isEmpty() || costText.isEmpty() || sellingText.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            FakeDatabase.addProduct(
                    name,
                    Integer.parseInt(qtyText),
                    Double.parseDouble(sellingText),
                    Double.parseDouble(costText),
                    distributor
            );
            Toast.makeText(this, "Product added", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
