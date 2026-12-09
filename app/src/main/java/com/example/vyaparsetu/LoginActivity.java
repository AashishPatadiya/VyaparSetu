package com.example.vyaparsetu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etIdentifier, etPassword;
    private RadioButton rbLoginVendor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etIdentifier = findViewById(R.id.et_identifier);
        etPassword = findViewById(R.id.et_password);
        rbLoginVendor = findViewById(R.id.rb_login_vendor);
        Button btnLogin = findViewById(R.id.btn_login);
        TextView tvForgotPassword = findViewById(R.id.tv_forgot_password);
        TextView tvRegister = findViewById(R.id.tv_register);

        // Login Button Click Handler
        btnLogin.setOnClickListener(v -> handleLogin());

        // Forgot Password Click Handler
        tvForgotPassword.setOnClickListener(v -> 
            Toast.makeText(this, R.string.forgot_password_message, Toast.LENGTH_SHORT).show()
        );

        // Sign Up / Register Click Handler
        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void handleLogin() {
        String identifier = etIdentifier.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (identifier.isEmpty()) {
            etIdentifier.setError(getString(R.string.error_empty_identifier));
            etIdentifier.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError(getString(R.string.error_empty_password));
            etPassword.requestFocus();
            return;
        }

        boolean isVendor = rbLoginVendor.isChecked();
        String roleName = isVendor ? "Vendor" : "Customer";

        Toast.makeText(this, getString(R.string.login_success) + " (" + roleName + ")", Toast.LENGTH_SHORT).show();

        Intent intent;
        if (isVendor) {
            intent = new Intent(LoginActivity.this, VendorDashboardActivity.class);
        } else {
            intent = new Intent(LoginActivity.this, UserDashboardActivity.class);
        }

        intent.putExtra("EXTRA_USER_IDENTIFIER", identifier);
        startActivity(intent);
        finish();
    }
}
