package com.example.belajarandroin10pplg2;

public class SiswaModel {
     String nama;
     String nabsen;
     String alamat;
     int imageuser;
    String detail;

    public SiswaModel(String nama, String nabsen, String alamat, int imageuser , String detail) {
        this.nama = nama;
        this.nabsen = nabsen;
        this.alamat = alamat;
        this.imageuser = imageuser;
        this.detail = detail;
    }

    // Getter
    public String getDetail() {
        return detail;
    }

    public String getNama() {
        return nama;
    }

    public String getNabsen() {
        return nabsen;
    }

    public String getAlamat() {
        return alamat;
    }

    public int getImageuser() {
        return imageuser;
    }
}