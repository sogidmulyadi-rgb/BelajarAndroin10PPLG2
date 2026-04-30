package com.example.belajarandroin10pplg2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Register extends AppCompatActivity {

    Button btnRegister;
    EditText edUsername, edPassword, edEmail, edAddress, edPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        edUsername = findViewById(R.id.edUsername);
        edPassword = findViewById(R.id.edPassword);
        edEmail = findViewById(R.id.edEmail);
        edAddress = findViewById(R.id.edAddress);
        edPhone = findViewById(R.id.edPhone);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = edUsername.getText().toString();
                String password = edPassword.getText().toString();
                String email = edEmail.getText().toString();
                String address = edAddress.getText().toString();
                String phone = edPhone.getText().toString();

                if (!username.isEmpty() && !password.isEmpty() && !email.isEmpty() && !address.isEmpty() && !phone.isEmpty()) {

                    Toast.makeText(Register.this, "Sukses Register", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(Register.this, ConfirmRegister.class);
                    intent.putExtra("nama_user", username);
                    intent.putExtra("email", email);
                    intent.putExtra("alamat", address);
                    intent.putExtra("nomor_hp", phone);

                    startActivity(intent);


                } else {
                    Toast.makeText(Register.this, "Data harus diisi semua!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}