package com.example.stockcollegeapp.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.stockcollegeapp.data.FakeDatabase;
import com.example.stockcollegeapp.databinding.ActivityLoginBinding;
import com.example.stockcollegeapp.ui.dashboard.DashboardActivity;

public class LoginActivity extends AppCompatActivity {
    private ActivityLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnLogin.setOnClickListener(v -> {
            String email = binding.etEmail.getText().toString().trim();
            String password = binding.etPassword.getText().toString().trim();

            if (email.equals(FakeDatabase.savedEmail) && password.equals(FakeDatabase.savedPassword)) {
                startActivity(new Intent(this, DashboardActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
            }
        });

        binding.tvSignup.setOnClickListener(v -> startActivity(new Intent(this, SignupActivity.class)));
    }
}
