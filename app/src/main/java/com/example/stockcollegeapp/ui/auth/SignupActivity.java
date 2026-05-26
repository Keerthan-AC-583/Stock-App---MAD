package com.example.stockcollegeapp.ui.auth;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.stockcollegeapp.data.FakeDatabase;
import com.example.stockcollegeapp.databinding.ActivitySignupBinding;

public class SignupActivity extends AppCompatActivity {
    private ActivitySignupBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnSignup.setOnClickListener(v -> {
            FakeDatabase.savedName = binding.etName.getText().toString().trim();
            FakeDatabase.savedEmail = binding.etEmail.getText().toString().trim();
            FakeDatabase.savedPassword = binding.etPassword.getText().toString().trim();
            Toast.makeText(this, "Signup successful. Now login.", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
