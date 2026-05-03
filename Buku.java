package com.mycompany.utspbo;

public class Buku {

    private int id;
    private String judul;
    private String penulis;
    private int tahun;
    private Penerbit penerbit;
    private static final String TABLE = "buku";

    public Buku(int id, String judul, String penulis, int tahun, Penerbit penerbit) {
        this.id = id;
        this.judul = judul;
        this.penulis = penulis;
        this.tahun = tahun;
        this.penerbit = penerbit;
    }

    public void index() {
        System.out.println("SELECT * FROM " + TABLE + ";");
    }

    public void store() {
        System.out.println("INSERT INTO " + TABLE + " (id, judul, penulis, tahun, penerbit_id) VALUES ("
                + id + ", '" + judul + "', '" + penulis + "', " + tahun
                + ", " + penerbit.getId() + ");");
    }

    public void update() {
        System.out.println("UPDATE " + TABLE + " SET judul='" + judul
                + "', penulis='" + penulis + "', tahun=" + tahun
                + ", penerbit_id=" + penerbit.getId() + " WHERE id=" + id + ";");
    }

    public void destroy() {
        System.out.println("DELETE FROM " + TABLE + " WHERE id=" + id + ";");
    }
}