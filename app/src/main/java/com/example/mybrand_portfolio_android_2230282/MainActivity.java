package com.example.mybrand_portfolio_android_2230282;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etStudentId;
    private TextInputEditText etPassword;
    private MaterialCheckBox cbRememberMe;
    private MaterialButton btnLogin;
    private TextView tvError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        etStudentId = findViewById(R.id.etStudentId);
        etPassword = findViewById(R.id.etPassword);
        cbRememberMe = findViewById(R.id.cbRememberMe);
        btnLogin = findViewById(R.id.btnLogin);
        tvError = findViewById(R.id.tvError);

        // Set login button click listener
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLogin();
            }
        });
    }

    private void handleLogin() {
        // Hide error message initially
        tvError.setVisibility(View.GONE);

        // Get input values
        String studentId = etStudentId.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        boolean rememberMe = cbRememberMe.isChecked();

        // Basic validation
        if (studentId.isEmpty()) {
            tvError.setText("Please enter Student ID");
            tvError.setVisibility(View.VISIBLE);
            return;
        }

        if (password.isEmpty()) {
            tvError.setText("Please enter Password");
            tvError.setVisibility(View.VISIBLE);
            return;
        }

        // Example validation logic
        // TODO: Replace with your actual authentication logic
        if (validateLogin(studentId, password)) {
            // Login successful
            tvError.setVisibility(View.GONE);
            // Navigate to Profile Screen
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
            finish();
        } else {
            // Login failed
            tvError.setText(R.string.invalid_login);
            tvError.setVisibility(View.VISIBLE);
        }
    }

    private boolean validateLogin(String studentId, String password) {
        // Validation for Student: Pusetso Borantisi (ID: 2230282)
        // Password format: First 3 letters of surname + @ + last 4 digits of Student ID
        // Expected: Bor@0282

        String validStudentId = "2230282";
        String validPassword = "Bor@0282";

        return studentId.equals(validStudentId) && password.equals(validPassword);
    }
}
