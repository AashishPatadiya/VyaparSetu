package com.example.vyaparsetu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPassword;
    private RadioButton rbVendor;
    private FirebaseHelper firebaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        firebaseHelper = new FirebaseHelper(this);

        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        rbVendor = findViewById(R.id.rb_vendor);
        Button btnRegister = findViewById(R.id.btn_register);
        TextView tvLoginLink = findViewById(R.id.tv_login_link);

        // Register Button Click
        btnRegister.setOnClickListener(v -> handleRegistration());

        // Already have an account? Go back to Login
        tvLoginLink.setOnClickListener(v -> finish());
    }

    private void handleRegistration() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError(getString(R.string.error_empty_name));
            etName.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            etEmail.setError(getString(R.string.error_empty_email));
            etEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError(getString(R.string.error_empty_password));
            etPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            etPassword.setError(getString(R.string.error_short_password));
            etPassword.requestFocus();
            return;
        }

        boolean isVendor = rbVendor.isChecked();
        String roleName = isVendor ? "Vendor" : "User";

        // Store user login info and role in Firebase
        firebaseHelper.registerUser(name, email, password, roleName, new FirebaseHelper.AuthCallback() {
            @Override
            public void onSuccess(User user) {
                String welcomeMsg = "Welcome " + user.getName() + "! " + getString(R.string.register_success);
                Toast.makeText(RegisterActivity.this, welcomeMsg, Toast.LENGTH_SHORT).show();

                Intent intent;
                if ("Vendor".equalsIgnoreCase(user.getRole())) {
                    intent = new Intent(RegisterActivity.this, VendorDashboardActivity.class);
                } else {
                    intent = new Intent(RegisterActivity.this, UserDashboardActivity.class);
                }

                intent.putExtra("EXTRA_USER_IDENTIFIER", user.getName() + " (" + user.getEmail() + ")");
                startActivity(intent);
                finish();
            }

            @Override
            public void onFailure(String errorMessage) {
                Toast.makeText(RegisterActivity.this, "Registration Error: " + errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
