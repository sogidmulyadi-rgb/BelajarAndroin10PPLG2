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

public class ListSiswa extends AppCompatActivity {

    private ArrayList<SiswaModel> listDataSiswa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_siswa);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        RecyclerView rvListSiswa = findViewById(R.id.rvListSiswa);

        // 2. Inisialisasi dan Isi Data
        listDataSiswa = new ArrayList<>();
        isiDataSiswa();


        AdapterListSiswa adapter = new AdapterListSiswa(listDataSiswa, siswa -> {

            Intent intent = new Intent(ListSiswa.this, DetailListSiswa.class);

            Toast.makeText(ListSiswa.this, "Memilih: " + siswa.getNama(), Toast.LENGTH_SHORT).show();

            intent.putExtra("detail", siswa.getDetail());
            intent.putExtra("nama", siswa.getNama());
            intent.putExtra("nabsen", siswa.getNabsen());
            intent.putExtra("alamat", siswa.getAlamat());
            intent.putExtra("imageuser", siswa.getImageuser());

            startActivity(intent);
        });

        rvListSiswa.setAdapter(adapter);
        rvListSiswa.setLayoutManager(new LinearLayoutManager(this));
    }

    private void isiDataSiswa() {
        listDataSiswa.add(new SiswaModel("albay", "1", "Jati", R.drawable.img_5, "ini detail siswa"));
        listDataSiswa.add(new SiswaModel("abdillah", "2", "Kudus", R.drawable.img_5, "ini detail siswa"));
        listDataSiswa.add(new SiswaModel("radit", "34", "menara", R.drawable.img_5, "ini detail siswa"));
        listDataSiswa.add(new SiswaModel("irham", "20", "jepara", R.drawable.img_5, "ini detail siswa"));
        listDataSiswa.add(new SiswaModel("edgard", "11", "semarang", R.drawable.img_5, "ini detail siswa"));
        listDataSiswa.add(new SiswaModel("hubaib", "18", "Kudus", R.drawable.img_5, "ini detail siswa"));
        listDataSiswa.add(new SiswaModel("miftah", "25", "kudus", R.drawable.img_5, "ini detail siswa"));
        listDataSiswa.add(new SiswaModel("asa", "23", "jakarta", R.drawable.img_5, "ini detail siswa"));
        listDataSiswa.add(new SiswaModel("hisbul", "17", "kudus", R.drawable.img_5, "ini detail siswa"));
        listDataSiswa.add(new SiswaModel("kitaro", "22", "Kudus", R.drawable.img_5, "ini detail siswa"));
    }
}