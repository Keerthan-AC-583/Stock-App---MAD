package com.example.stockcollegeapp.utils;

import android.content.Context;
import com.example.stockcollegeapp.data.FakeDatabase;
import com.example.stockcollegeapp.data.Product;

public class AppUtils {
    public static final double MAX_CHART_VALUE_FALLBACK = 1.0;

    public static int getTotalProducts() {
        return FakeDatabase.products.size();
    }

    public static int getLowStockCount() {
        int count = 0;
        for (Product p : FakeDatabase.products) {
            if (p.getQuantity() < 3) count++;
        }
        return count;
    }

    public static double getInventoryValue() {
        double total = 0;
        for (Product p : FakeDatabase.products) {
            total += p.getCurrentStockValue();
        }
        return total;
    }

    public static double getTotalInvestment() {
        double total = 0;
        for (Product p : FakeDatabase.products) {
            total += p.getInvestmentAmount();
        }
        return total;
    }

    public static double getTotalGrossToday() {
        double total = 0;
        for (Product p : FakeDatabase.products) {
            total += p.getGrossAmount();
        }
        return total;
    }

    public static double getTotalProfitToday() {
        double total = 0;
        for (Product p : FakeDatabase.products) {
            total += p.getProfitToday();
        }
        return total;
    }

    public static String getTopDistributorSummary() {
        String distributor = "No distributor";
        double maxInvestment = 0;
        for (Product p : FakeDatabase.products) {
            double total = getDistributorInvestment(p.getDistributorName());
            if (total > maxInvestment) {
                maxInvestment = total;
                distributor = p.getDistributorName();
            }
        }
        return distributor + " - Rs." + String.format("%.2f", maxInvestment);
    }

    public static double getDistributorInvestment(String distributorName) {
        double total = 0;
        for (Product p : FakeDatabase.products) {
            if (p.getDistributorName().equals(distributorName)) {
                total += p.getInvestmentAmount();
            }
        }
        return total;
    }

    public static String getLowStockMessage() {
        StringBuilder builder = new StringBuilder();
        for (Product p : FakeDatabase.products) {
            if (p.getQuantity() < 3) {
                builder.append(p.getName()).append(" stock is only ").append(p.getQuantity()).append("\n");
            }
        }
        return builder.toString().trim();
    }

    public static void seedIfNeeded(Context context) { }
}
