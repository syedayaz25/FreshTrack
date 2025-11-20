package com.example.freshtrack;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    List<ProductEntity> productList;

    public ProductAdapter(List<ProductEntity> productList) {
        this.productList = productList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ProductEntity p = productList.get(position);

        holder.tvName.setText(p.getName());
        holder.tvMfd.setText("MFD: " + p.getManufactureDate());
        holder.tvExp.setText("EXP: " + p.getExpiryDate());
        holder.tvQty.setText("Qty: " + p.getQuantity());
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvName, tvMfd, tvExp, tvQty;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvName = itemView.findViewById(R.id.tvProductName);
            tvMfd = itemView.findViewById(R.id.tvManufacture);
            tvExp = itemView.findViewById(R.id.tvExpiry);
            tvQty = itemView.findViewById(R.id.tvQuantity);
        }
    }
}
