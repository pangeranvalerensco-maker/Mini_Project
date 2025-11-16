package com.example.kelasku.models;

public class Kelas {
    private String kode;
    private String nama;
    private String deskripsi;
    private int kapasitas;
    private double harga;

    public Kelas(String kode, String nama, String deskripsi, int kapasitas, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.deskripsi = deskripsi;
        this.kapasitas = kapasitas;
        this.harga = harga;
    }

    public String getKode() { return kode; }
    public void setKode(String kode) { this.kode = kode; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }

    public int getKapasitas() { return kapasitas; }
    public void setKapasitas(int kapasitas) { this.kapasitas = kapasitas; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
}
