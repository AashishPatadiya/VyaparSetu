package com.example.vyaparsetu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class VendorAdapter extends RecyclerView.Adapter<VendorAdapter.VendorViewHolder> {

    private final List<Vendor> vendorList;
    private final OnVendorClickListener listener;

    public interface OnVendorClickListener {
        void onVendorClick(Vendor vendor);
    }

    public VendorAdapter(List<Vendor> vendorList, OnVendorClickListener listener) {
        this.vendorList = vendorList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VendorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_vendor, parent, false);
        return new VendorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VendorViewHolder holder, int position) {
        Vendor vendor = vendorList.get(position);
        holder.tvName.setText(vendor.getName());
        holder.tvCategory.setText(vendor.getCategory());
        holder.tvRating.setText(String.valueOf(vendor.getRating()));
        holder.tvLocation.setText(vendor.getLocation());
        holder.tvDescription.setText(vendor.getDescription());

        holder.btnViewProfile.setOnClickListener(v -> {
            if (listener != null) {
                listener.onVendorClick(vendor);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onVendorClick(vendor);
            }
        });
    }

    @Override
    public int getItemCount() {
        return vendorList.size();
    }

    public static class VendorViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCategory, tvRating, tvLocation, tvDescription;
        Button btnViewProfile;

        public VendorViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_vendor_name);
            tvCategory = itemView.findViewById(R.id.tv_vendor_category);
            tvRating = itemView.findViewById(R.id.tv_vendor_rating);
            tvLocation = itemView.findViewById(R.id.tv_vendor_location);
            tvDescription = itemView.findViewById(R.id.tv_vendor_description);
            btnViewProfile = itemView.findViewById(R.id.btn_view_profile);
        }
    }
}
