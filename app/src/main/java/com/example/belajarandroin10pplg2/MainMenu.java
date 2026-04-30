package com.example.belajarandroin10pplg2;

import android.content.Intent; // Tambahkan ini untuk pindah halaman
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;   // Tambahkan ini untuk Button
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainMenu extends AppCompatActivity {

    TextView tvWelcome;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_menu);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnLogout = findViewById(R.id.btnLogout);

        SharedPreferences sharedPref = getSharedPreferences("namauser", MODE_PRIVATE);
        String namaUser = sharedPref.getString("username", "Guest");


        tvWelcome.setText("Selamat Datang, " + namaUser);

        // LOGOUT
        btnLogout.setOnClickListener(v -> {
            // mengecek dari data yang ada di sharedpreferences
            SharedPreferences.Editor editor = sharedPref.edit();
            // Hapus semua data login (isLoggedIn jadi hilang)
            editor.clear();
            editor.apply();

            // pindah lagi ke login page
            Intent intent = new Intent(MainMenu.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}