package com.example.belajarandroin10pplg2;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ConfirmRegister extends AppCompatActivity {

    TextView tvUsernameLogin;
    TextView tvEmailLogin;
    TextView tvAddressLogin;
    TextView tvNomorWALogin;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirm_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvUsernameLogin = (TextView) findViewById(R.id.tvUsernameLogin);
        tvEmailLogin = (TextView) findViewById(R.id.tvEmailLogin);
        tvAddressLogin = (TextView) findViewById(R.id.tvAddressLogin);
        tvNomorWALogin = (TextView) findViewById(R.id.tvNomorWALogin);


        String username = getIntent().getStringExtra("nama_user");
        String email = getIntent().getStringExtra("email");
        String address = getIntent().getStringExtra("alamat");
        String phone = getIntent().getStringExtra("nomor_hp");

        tvUsernameLogin.setText("welcome: " + username);
        tvEmailLogin.setText("your email is" + email);
        tvAddressLogin.setText("your address is" + address);
        tvNomorWALogin.setText("your phone number is" + phone);


    }
}