package com.example.kelasku.models;

public class Peserta {
    private String nama;
    private String email;
    private String hp;

    public Peserta(String nama, String email, String hp) {
        this.nama = nama;
        this.email = email;
        this.hp = hp;
    }

    public String getNama() { return nama; }
    public String getEmail() { return email; }
    public String getHp() { return hp; }
}
