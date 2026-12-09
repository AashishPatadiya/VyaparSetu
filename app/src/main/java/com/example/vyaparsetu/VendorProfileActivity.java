package com.example.vyaparsetu;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VendorProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vendor_profile);

        TextView tvName = findViewById(R.id.tv_profile_name);
        TextView tvCategory = findViewById(R.id.tv_profile_category);
        TextView tvLocation = findViewById(R.id.tv_profile_location);
        TextView tvDescription = findViewById(R.id.tv_profile_description);
        TextView tvPhone = findViewById(R.id.tv_profile_phone);
        TextView tvEmail = findViewById(R.id.tv_profile_email);
        Button btnContact = findViewById(R.id.btn_contact_vendor);

        Vendor vendor = (Vendor) getIntent().getSerializableExtra("EXTRA_VENDOR");

        if (vendor != null) {
            tvName.setText(vendor.getName());
            tvCategory.setText(vendor.getCategory());
            tvLocation.setText("📍 " + vendor.getLocation());
            tvDescription.setText(vendor.getDescription());
            tvPhone.setText("📞 Phone: " + vendor.getPhone());
            tvEmail.setText("✉️ Email: " + vendor.getEmail());

            btnContact.setOnClickListener(v -> 
                Toast.makeText(this, "Opening inquiry chat with " + vendor.getName() + "...", Toast.LENGTH_LONG).show()
            );
        } else {
            tvName.setText("Vendor Profile");
            tvCategory.setText("Wholesale Seller");
            tvLocation.setText("📍 India");
            tvDescription.setText("No additional details available.");
            tvPhone.setText("📞 Phone: N/A");
            tvEmail.setText("✉️ Email: N/A");

            btnContact.setOnClickListener(v -> 
                Toast.makeText(this, "Inquiry feature unavailable.", Toast.LENGTH_SHORT).show()
            );
        }
    }
}
