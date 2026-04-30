package com.example.belajarandroin10pplg2;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailMusic extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_music);

        ImageView imgDetail = findViewById(R.id.imgmusic);
        TextView tvJudulDetail = findViewById(R.id.tvnamamusic);
        TextView tvArtisDetail = findViewById(R.id.tvnamaartist);
        TextView tvNomerDetail = findViewById(R.id.tvnomermusic);

        String judul = getIntent().getStringExtra("judul");
        String artis = getIntent().getStringExtra("artis");
        String nomer = getIntent().getStringExtra("nomer");
        int gambar = getIntent().getIntExtra("gambar", 0);

        // Menampilkan datanya
        tvJudulDetail.setText(judul);
        tvArtisDetail.setText(artis);
        tvNomerDetail.setText(nomer);
        imgDetail.setImageResource(gambar);
    }
}