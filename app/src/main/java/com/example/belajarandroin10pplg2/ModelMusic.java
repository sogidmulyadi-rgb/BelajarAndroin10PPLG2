package com.example.belajarandroin10pplg2;

public class ModelMusic {
    private String judul;
    private String artist;
    private String nomer;
    // kenapa int karena sistem mencari menggunakan nomor ID gambarnya
    private int imagemusic;

    // constructor yang mengirimkan data ke adapter
    public ModelMusic(String judul, String artist, String nomer, int imagemusic) {
        this.judul = judul;
        this.artist = artist;
        this.nomer = nomer;
        this.imagemusic = imagemusic;
    }

    // adapter mengambil data satu2 di sini, nanti datanya di tampilin di adapter
    public String getJudul() {
        return judul;
    }

    public String getArtist() {
        return artist;
    }

    public String getNomer() {
        return nomer;
    }

    public int getImagemusic() {
        return imagemusic;

    }

}