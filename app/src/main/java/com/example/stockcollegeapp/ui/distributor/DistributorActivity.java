package com.example.stockcollegeapp.ui.distributor;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.stockcollegeapp.R;
import com.example.stockcollegeapp.data.FakeDatabase;
import com.example.stockcollegeapp.data.Product;
import com.example.stockcollegeapp.databinding.ActivityDistributorBinding;

import java.text.DecimalFormat;
import java.util.LinkedHashMap;
import java.util.Map;

public class DistributorActivity extends AppCompatActivity {
    private ActivityDistributorBinding binding;
    private final DecimalFormat money = new DecimalFormat("Rs.#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDistributorBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        renderLedger();
    }

    private void renderLedger() {
        Map<String, DistributorTotals> totalsMap = new LinkedHashMap<>();
        for (Product product : FakeDatabase.products) {
            DistributorTotals totals = totalsMap.get(product.getDistributorName());
            if (totals == null) {
                totals = new DistributorTotals();
                totalsMap.put(product.getDistributorName(), totals);
            }
            totals.products++;
            totals.investment += product.getInvestmentAmount();
            totals.gross += product.getGrossAmount();
            totals.originalStock += product.getCurrentStockValue();
            totals.profit += product.getProfitToday();
            totals.details.append(product.getName())
                    .append(": invested ")
                    .append(money.format(product.getInvestmentAmount()))
                    .append(", gross ")
                    .append(money.format(product.getGrossAmount()))
                    .append("\n");
        }

        binding.listDistributor.removeAllViews();
        for (Map.Entry<String, DistributorTotals> entry : totalsMap.entrySet()) {
            binding.listDistributor.addView(createDistributorCard(entry.getKey(), entry.getValue()));
        }
    }

    private LinearLayout createDistributorCard(String distributorName, DistributorTotals totals) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundResource(R.drawable.bg_card);
        card.setPadding(dp(16), dp(14), dp(16), dp(14));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, dp(12));
        card.setLayoutParams(params);

        TextView title = makeText(distributorName, 19, Color.parseColor("#1C2333"), true);
        TextView summary = makeText(
                "Products: " + totals.products
                        + "\nInvestment: " + money.format(totals.investment)
                        + "\nCurrent original stock: " + money.format(totals.originalStock)
                        + "\nGross today: " + money.format(totals.gross)
                        + "\nProfit today: " + money.format(totals.profit),
                15,
                Color.parseColor("#697386"),
                false
        );
        TextView details = makeText(totals.details.toString().trim(), 14, Color.parseColor("#1C2333"), false);
        details.setPadding(0, dp(8), 0, 0);

        card.addView(title);
        card.addView(summary);
        card.addView(details);
        return card;
    }

    private TextView makeText(String text, int sizeSp, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(sizeSp);
        view.setTextColor(color);
        if (bold) view.setTypeface(view.getTypeface(), android.graphics.Typeface.BOLD);
        view.setLineSpacing(dp(2), 1.0f);
        return view;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private static class DistributorTotals {
        int products;
        double investment;
        double originalStock;
        double gross;
        double profit;
        StringBuilder details = new StringBuilder();
    }
}
