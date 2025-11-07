package com.tugas6.tugas6.models;

public class Obat {
    private String kodeObat;
    private String namaObat;
    private String kategori;
    private int stok;
    private double harga;
    private String deskripsi;
    private String namaSupplier;
    private String noSupplier;

    public Obat() {
    }

    // Konstruktor untuk data
    public Obat(String kodeObat, String namaObat, String kategori, int stok, double harga, String deskripsi,
            String namaSupplier, String noSupplier) {
        this.kodeObat = kodeObat;
        this.namaObat = namaObat;
        this.kategori = kategori;
        this.stok = stok;
        this.harga = harga;
        this.deskripsi = deskripsi;
        this.namaSupplier = namaSupplier;
        this.noSupplier = noSupplier;
    }

    public String getKodeObat() {
        return kodeObat;
    }

    public void setKodeObat(String kodeObat) {
        this.kodeObat = kodeObat;
    }

    public String getNamaObat() {
        return namaObat;
    }

    public void setNamaObat(String namaObat) {
        this.namaObat = namaObat;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getNamaSupplier() {
        return namaSupplier;
    }

    public void setNamaSupplier(String namaSupplier) {
        this.namaSupplier = namaSupplier;
    }

    public String getNoSupplier() {
        return noSupplier;
    }

    public void setNoSupplier(String noSupplier) {
        this.noSupplier = noSupplier;
    }
}