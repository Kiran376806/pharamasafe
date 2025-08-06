package com.example.pharmasafe;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class signup extends AppCompatActivity {

    EditText etName, etEmail, etPassword;
    Spinner roleSpinner;
    Button btnSignup;
    TextView tvGoToLogin;
    ImageView ivTogglePassword;

    String[] roles = {"Select Role", "Admin", "Staff"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Initialize views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        roleSpinner = findViewById(R.id.roleSpinner);
        btnSignup = findViewById(R.id.btnSignup);
        tvGoToLogin = findViewById(R.id.tvGoToLogin);
        ivTogglePassword = findViewById(R.id.ivTogglePassword);

        // Password eye toggle
        ivTogglePassword.setOnClickListener(v -> {
            if (etPassword.getInputType() == (InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD)) {
                etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                ivTogglePassword.setImageResource(R.drawable.ic_eyeopen); // eye open
            } else {
                etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                ivTogglePassword.setImageResource(R.drawable.ic_eyeclose); // eye close
            }
            etPassword.setSelection(etPassword.getText().length());
        });

        // Spinner setup
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, roles);
        roleSpinner.setAdapter(adapter);

        // Signup button logic
        btnSignup.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String role = roleSpinner.getSelectedItem().toString();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty() || role.equals("Select Role")) {
                Toast.makeText(this, "Please fill all fields and select role", Toast.LENGTH_SHORT).show();
                return;
            }

            // TODO: Save to Firebase/SQLite here
            Toast.makeText(this, "Signup Success", Toast.LENGTH_SHORT).show();

            // Role-based navigation
            if (role.equals("Admin")) {
                startActivity(new Intent(this, admindashboard.class));
            } else if (role.equals("Staff")) {
                Intent intent = new Intent(this, staffdashboard.class);
                intent.putExtra("staffName", name); // pass name to show in drawer
                startActivity(intent);
            }

            finish(); // optional to prevent back to signup
        });

        // Already have account
        tvGoToLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, login.class));
            finish();
        });
    }
}
