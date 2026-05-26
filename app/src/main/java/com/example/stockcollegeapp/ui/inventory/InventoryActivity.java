package com.example.stockcollegeapp.ui.inventory;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.stockcollegeapp.data.FakeDatabase;
import com.example.stockcollegeapp.databinding.ActivityInventoryBinding;
import com.example.stockcollegeapp.ui.add.AddProductActivity;

public class InventoryActivity extends AppCompatActivity {
    private ActivityInventoryBinding binding;
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityInventoryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.recyclerProducts.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductAdapter(this, FakeDatabase.products);
        binding.recyclerProducts.setAdapter(adapter);

        binding.btnAddProduct.setOnClickListener(v -> startActivity(new Intent(this, AddProductActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) adapter.notifyDataSetChanged();
    }
}
