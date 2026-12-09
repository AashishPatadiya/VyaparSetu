package com.example.vyaparsetu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UserDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        TextView tvUserEmail = findViewById(R.id.tv_user_email);
        Button btnLogout = findViewById(R.id.btn_logout);

        String emailExtra = getIntent().getStringExtra("EXTRA_USER_IDENTIFIER");
        if (emailExtra != null && !emailExtra.isEmpty()) {
            tvUserEmail.setText(emailExtra);
        } else {
            tvUserEmail.setText(R.string.email_address_hint);
        }

        // Feature clicks
        findViewById(R.id.btn_browse_products).setOnClickListener(v -> {
            Intent intent = new Intent(UserDashboardActivity.this, VendorListActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.btn_my_orders).setOnClickListener(v -> 
            Toast.makeText(this, "Opening My Orders...", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btn_send_inquiries).setOnClickListener(v -> 
            Toast.makeText(this, "Opening Price Quote Request Form...", Toast.LENGTH_SHORT).show()
        );

        // Logout
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(UserDashboardActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
