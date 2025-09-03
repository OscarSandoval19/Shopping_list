package com.example.proyectoai;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectoai.model.ShoppingItem;
import com.google.android.material.chip.Chip;

import java.util.List;

public class ShoppingAdapter extends RecyclerView.Adapter<ShoppingAdapter.ViewHolder> {
    private List<ShoppingItem> items;

    public ShoppingAdapter(List<ShoppingItem> items) {
        this.items = items;
    }

    public void updateItems(List<ShoppingItem> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_shopping, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ShoppingItem item = items.get(position);
        holder.productNameText.setText(item.getProductName());
        holder.dateText.setText(item.getDate());
        holder.statusChip.setText(item.getStatus());

        // Cambiar el color del chip según el estado
        if (item.getStatus().equals("Comprado")) {
            holder.statusChip.setChipBackgroundColorResource(R.color.teal_200);
        } else {
            holder.statusChip.setChipBackgroundColorResource(R.color.purple_200);
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView productNameText;
        TextView dateText;
        Chip statusChip;

        ViewHolder(View itemView) {
            super(itemView);
            productNameText = itemView.findViewById(R.id.productNameText);
            dateText = itemView.findViewById(R.id.dateText);
            statusChip = itemView.findViewById(R.id.statusChip);
        }
    }
}
