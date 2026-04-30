package com.example.belajarandroin10pplg2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class ListMusicnya extends AppCompatActivity {

    // meng grup kan arraynya dari modelmusic.java
    private ArrayList<ModelMusic> listDataMusic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_musicnya);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView rvListMusic = findViewById(R.id.rvListMusic);
        rvListMusic.setHasFixedSize(true);
        rvListMusic.setLayoutManager(new LinearLayoutManager(this));

        // arraynya di masukkan ke dalam listDataMusic
        listDataMusic = new ArrayList<>();
        isiDataMusic();

        AdapterMusic adapterMusic = new AdapterMusic(listDataMusic, music -> {
            // memunculkan Toast kalo di pencet
            Toast.makeText(this, "Memulai music: " + music.getJudul(), Toast.LENGTH_SHORT).show();

            // memindahkan data ke DetailMusic sambil membawa datanya (kurir)
            Intent intent = new Intent(ListMusicnya.this, DetailMusic.class);
            intent.putExtra("judul", music.getJudul());
            intent.putExtra("artis", music.getArtist());
            intent.putExtra("nomer", music.getNomer());
            intent.putExtra("gambar", music.getImagemusic());
            // melempar pengguna ke dedailmusic (ganti halaman detail)
            startActivity(intent);
        });

        // menyerahkan adapter bekerja membuat tampilanya
        rvListMusic.setAdapter(adapterMusic);
    }

    // membuat isi data musiknya lalu nanti di kirimkan ke adapter, dan di cetak adapter
    private void isiDataMusic() {
        listDataMusic.add(new ModelMusic("Dandelions", "Ruth B", "1", R.drawable.img_9));
        listDataMusic.add(new ModelMusic("Blinding Lights", "The Weeknd", "2", R.drawable.img_10));
        listDataMusic.add(new ModelMusic("Shape of You", "Ed Sheeran", "3", R.drawable.img_11));
        listDataMusic.add(new ModelMusic("Someone Like You", "Adele", "4", R.drawable.img_12));
        listDataMusic.add(new ModelMusic("Bohemian Rhapsody", "Queen", "5", R.drawable.img_13));
        listDataMusic.add(new ModelMusic("Stay", "Justin Bieber", "6", R.drawable.img_14));
        listDataMusic.add(new ModelMusic("Perfect", "Ed Sheeran", "7", R.drawable.img_15));
        listDataMusic.add(new ModelMusic("Happier", "Olivia Rodrigo", "8", R.drawable.img_16));
        listDataMusic.add(new ModelMusic("Ghost", "Justin Bieber", "9", R.drawable.img_17));
        listDataMusic.add(new ModelMusic("Night Changes", "One Direction", "10", R.drawable.img_18));
    }
}