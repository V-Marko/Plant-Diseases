package com.example.plantdiseases;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class FarmAdapter extends RecyclerView.Adapter<FarmAdapter.VH> {

    public interface OnClick { void onFarm(Farm farm); }

    private final List<Farm> items = new ArrayList<>();
    private final OnClick listener;

    public FarmAdapter(OnClick listener) { this.listener = listener; }

    public void setItems(List<Farm> list) {
        items.clear();
        items.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_farm, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Farm f = items.get(position);
        h.name.setText(f.name);
        h.location.setText(f.location);
        h.itemView.setOnClickListener(v -> listener.onFarm(f));
    }

    @Override
    public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView name, location;
        VH(View v) {
            super(v);
            name = v.findViewById(R.id.tvFarmName);
            location = v.findViewById(R.id.tvFarmLocation);
        }
    }
}