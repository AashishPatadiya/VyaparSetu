package com.example.vyaparsetu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class VendorListActivity extends AppCompatActivity {

    private final List<Vendor> allVendors = new ArrayList<>();
    private final List<Vendor> displayedVendors = new ArrayList<>();
    private VendorAdapter adapter;
    private FirebaseHelper firebaseHelper;

    private Button btnAll, btnCatering, btnDresses, btnPhotography, btnApparel, btnGroceries;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vendor_list);

        firebaseHelper = new FirebaseHelper(this);

        ImageView btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.recycler_vendors);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new VendorAdapter(displayedVendors, vendor -> {
            Intent intent = new Intent(VendorListActivity.this, VendorProfileActivity.class);
            intent.putExtra("EXTRA_VENDOR", vendor);
            startActivity(intent);
        });

        recyclerView.setAdapter(adapter);

        btnAll = findViewById(R.id.btn_cat_all);
        btnCatering = findViewById(R.id.btn_cat_catering);
        btnDresses = findViewById(R.id.btn_cat_dresses);
        btnPhotography = findViewById(R.id.btn_cat_photography);
        btnApparel = findViewById(R.id.btn_cat_apparel);
        btnGroceries = findViewById(R.id.btn_cat_groceries);

        setupCategoryClickListeners();

        loadVendorsFromFirebase();
    }

    private void loadVendorsFromFirebase() {
        firebaseHelper.getVendors(new FirebaseHelper.VendorCallback() {
            @Override
            public void onVendorsLoaded(List<Vendor> vendors) {
                allVendors.clear();
                allVendors.addAll(vendors);
                filterVendors("All");
            }

            @Override
            public void onError(String error) {
                // Fallback to sample data
                allVendors.clear();
                allVendors.addAll(FirebaseHelper.getSampleVendors());
                filterVendors("All");
            }
        });
    }

    private void setupCategoryClickListeners() {
        btnAll.setOnClickListener(v -> {
            setActiveCategoryButton(btnAll);
            filterVendors("All");
        });

        btnCatering.setOnClickListener(v -> {
            setActiveCategoryButton(btnCatering);
            filterVendors("Catering");
        });

        btnDresses.setOnClickListener(v -> {
            setActiveCategoryButton(btnDresses);
            filterVendors("Dresses");
        });

        btnPhotography.setOnClickListener(v -> {
            setActiveCategoryButton(btnPhotography);
            filterVendors("Photography");
        });

        btnApparel.setOnClickListener(v -> {
            setActiveCategoryButton(btnApparel);
            filterVendors("Apparel & Fabrics");
        });

        btnGroceries.setOnClickListener(v -> {
            setActiveCategoryButton(btnGroceries);
            filterVendors("Groceries & Food");
        });
    }

    private void setActiveCategoryButton(Button activeBtn) {
        Button[] buttons = {btnAll, btnCatering, btnDresses, btnPhotography, btnApparel, btnGroceries};
        for (Button btn : buttons) {
            if (btn == activeBtn) {
                btn.setBackgroundColor(getResources().getColor(R.color.primary, null));
                btn.setTextColor(getResources().getColor(R.color.white, null));
            } else {
                btn.setBackgroundColor(getResources().getColor(android.R.color.transparent, null));
                btn.setTextColor(getResources().getColor(R.color.primary, null));
            }
        }
    }

    private void filterVendors(String category) {
        displayedVendors.clear();
        if ("All".equals(category)) {
            displayedVendors.addAll(allVendors);
        } else {
            for (Vendor v : allVendors) {
                if (v.getCategory() != null && v.getCategory().equalsIgnoreCase(category)) {
                    displayedVendors.add(v);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
}
