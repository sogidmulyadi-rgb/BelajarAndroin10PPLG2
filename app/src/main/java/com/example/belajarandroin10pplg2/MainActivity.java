package com.example.belajarandroin10pplg2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText edUsername;
    EditText edPassword;
    Button btnLogin;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SharedPreferences sharedPref = getSharedPreferences("namauser", MODE_PRIVATE);
        // cek kalo dah masuk
        boolean sudahLogin = sharedPref.getBoolean("isLoggedIn", false);


        if (sudahLogin) {
            // Kalau sudah login, langsung lempar ke MainMenu, jangan ke halaman Login lagi
            startActivity(new Intent(MainActivity.this, MainMenu.class));
            finish();
        }

        // kalo belum login
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edUsername = (EditText) findViewById(R.id.edUsername);
        edPassword = (EditText) findViewById(R.id.edPassword);
        btnLogin = (Button) findViewById(R.id.btnLogin);
        btnRegister = (Button) findViewById(R.id.btnRegister);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = edUsername.getText().toString();
                String password = edPassword.getText().toString();

                if (username.equals("radit") && password.equals("admin")) {
                    SharedPreferences sharedPref = getSharedPreferences("namauser", MODE_PRIVATE);

                    SharedPreferences.Editor editor = sharedPref.edit();
                    // kalo dah login sistem bakalan mengigat username mu ke mainmenu
                    // jadi kalo dibuka lagi aplikasinya statusnya udah jadi true tanpa login ulang
                    editor.putBoolean("isLoggedIn", true);
                    // ini juga menyimpan data usernamemu
                    editor.putString("username", username);
                    editor.apply();

                    Toast.makeText(MainActivity.this, "Sukses Login", Toast.LENGTH_SHORT).show();
                    // ganti page ke mainmenu
                    startActivity(new Intent(MainActivity.this, MainMenu.class));
                    finish(); // Menutup MainActivity supaya gak bisa balik lagi pake tombol back
                } else {
                    // gagal
                    Toast.makeText(MainActivity.this, "Gagal Login", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ListSiswa.class);
                startActivity(intent);
            }
        });
    }
}
