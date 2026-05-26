package com.example.stockcollegeapp.ui.dashboard;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.stockcollegeapp.databinding.ActivityDashboardBinding;
import com.example.stockcollegeapp.ui.add.AddProductActivity;
import com.example.stockcollegeapp.ui.distributor.DistributorActivity;
import com.example.stockcollegeapp.ui.inventory.InventoryActivity;
import com.example.stockcollegeapp.ui.sell.SellProductActivity;
import com.example.stockcollegeapp.utils.AppUtils;

import java.text.DecimalFormat;

public class DashboardActivity extends AppCompatActivity {
    private ActivityDashboardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.cardInventory.setOnClickListener(v -> startActivity(new Intent(this, InventoryActivity.class)));
        binding.cardAdd.setOnClickListener(v -> startActivity(new Intent(this, AddProductActivity.class)));
        binding.cardSell.setOnClickListener(v -> startActivity(new Intent(this, SellProductActivity.class)));
        binding.cardDistributor.setOnClickListener(v -> startActivity(new Intent(this, DistributorActivity.class)));
        binding.cardAlert.setOnClickListener(v -> showAlerts());
    }

    @Override
    protected void onResume() {
        super.onResume();
        DecimalFormat format = new DecimalFormat("'Rs.'#,##0.00");
        binding.tvProducts.setText(String.valueOf(AppUtils.getTotalProducts()));
        binding.tvAlerts.setText(String.valueOf(AppUtils.getLowStockCount()));
        binding.tvValue.setText(format.format(AppUtils.getInventoryValue()));
        binding.tvInvestment.setText(format.format(AppUtils.getTotalInvestment()));
        binding.tvGross.setText(format.format(AppUtils.getTotalGrossToday()));
        binding.tvProfit.setText("Profit today: " + format.format(AppUtils.getTotalProfitToday()));
        binding.tvDistributor.setText("Top distributor investment: " + AppUtils.getTopDistributorSummary());
        binding.chartInvestment.invalidate();
        binding.chartSold.invalidate();

        if (AppUtils.getLowStockCount() > 0) {
            binding.tvBanner.setText("Alert: Some products are below stock 3");
        } else {
            binding.tvBanner.setText("All products are sufficiently stocked");
        }
    }

    private void showAlerts() {
        String msg = AppUtils.getLowStockMessage();
        if (msg.isEmpty()) msg = "No low stock items.";
        new AlertDialog.Builder(this)
                .setTitle("Low Stock Alerts")
                .setMessage(msg)
                .setPositiveButton("OK", null)
                .show();
    }
}
