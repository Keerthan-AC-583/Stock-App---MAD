package com.example.stockcollegeapp.ui.inventory;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.stockcollegeapp.R;
import com.example.stockcollegeapp.data.FakeDatabase;
import com.example.stockcollegeapp.data.Product;
import com.example.stockcollegeapp.ui.add.EditProductActivity;

import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {
    private final Context context;
    private final List<Product> productList;

    public ProductAdapter(Context context, List<Product> productList) {
        this.context = context;
        this.productList = productList;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.tvProductName.setText(product.getName());
        holder.tvProductDetails.setText(String.format(
                Locale.getDefault(),
                "Qty: %d | Sell: Rs.%.2f | Cost: Rs.%.2f\nDistributor: %s\nInvested: Rs.%.2f | Gross today: Rs.%.2f",
                product.getQuantity(),
                product.getSellingPrice(),
                product.getCostPrice(),
                product.getDistributorName(),
                product.getInvestmentAmount(),
                product.getGrossAmount()
        ));

        if (product.getQuantity() < 3) {
            holder.tvStockStatus.setText("Low Stock");
            holder.tvStockStatus.setBackgroundColor(holder.itemView.getResources().getColor(R.color.danger));
        } else {
            holder.tvStockStatus.setText("In Stock");
            holder.tvStockStatus.setBackgroundColor(holder.itemView.getResources().getColor(R.color.success));
        }

        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditProductActivity.class);
            intent.putExtra("product_id", product.getId());
            context.startActivity(intent);
        });

        holder.btnDelete.setOnClickListener(v -> new AlertDialog.Builder(context)
                .setTitle("Delete Product")
                .setMessage("Delete " + product.getName() + "?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    FakeDatabase.deleteProduct(product.getId());
                    notifyDataSetChanged();
                })
                .setNegativeButton("Cancel", null)
                .show());
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView tvProductName, tvProductDetails, tvStockStatus;
        Button btnEdit, btnDelete;

        ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductDetails = itemView.findViewById(R.id.tvProductDetails);
            tvStockStatus = itemView.findViewById(R.id.tvStockStatus);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
