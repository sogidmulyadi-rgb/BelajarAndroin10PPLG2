package com.example.belajarandroin10pplg2;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MusikLayout extends AppCompatActivity {

    private ImageView imgMusik;
    private TextView tvJudul;
    private TextView tvArtis;
    private TextView tvNomer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_musik_layout);

        android.view.View mainView = findViewById(R.id.layoutmusik);
        imgMusik = findViewById(R.id.imgmusic);
        tvJudul = findViewById(R.id.tvnamamusic);
        tvArtis = findViewById(R.id.tvnamaartist);
        tvNomer = findViewById(R.id.tvnomermusic);

        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }
    }
}