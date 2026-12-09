package com.example.vyaparsetu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VendorDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vendor_dashboard);

        TextView tvVendorEmail = findViewById(R.id.tv_vendor_email);
        Button btnLogout = findViewById(R.id.btn_logout);

        String emailExtra = getIntent().getStringExtra("EXTRA_USER_IDENTIFIER");
        if (emailExtra != null && !emailExtra.isEmpty()) {
            tvVendorEmail.setText(emailExtra);
        } else {
            tvVendorEmail.setText(R.string.email_address_hint);
        }

        // Feature clicks
        findViewById(R.id.btn_manage_inventory).setOnClickListener(v -> 
            Toast.makeText(this, "Opening Product Inventory...", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btn_buyer_enquiries).setOnClickListener(v -> 
            Toast.makeText(this, "Opening Buyer Price Enquiries...", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btn_analytics).setOnClickListener(v -> 
            Toast.makeText(this, "Opening Sales & Revenue Analytics...", Toast.LENGTH_SHORT).show()
        );

        // Logout
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(VendorDashboardActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
