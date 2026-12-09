package com.example.vyaparsetu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvUserIdentifier = findViewById(R.id.tv_user_identifier);
        Button btnLogout = findViewById(R.id.btn_logout);

        String extraIdentifier = getIntent().getStringExtra("EXTRA_USER_IDENTIFIER");
        String userIdentifier = (extraIdentifier != null && !extraIdentifier.isEmpty()) ? extraIdentifier : "Demo User";
        tvUserIdentifier.setText(userIdentifier);

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
