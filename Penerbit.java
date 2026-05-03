package com.mycompany.utspbo;

public class Penerbit {

    private int id;
    private String namaPenerbit;
    private String alamatPenerbit;
    private static final String TABLE = "penerbit";

    public Penerbit(int id, String namaPenerbit, String alamatPenerbit) {
        this.id = id;
        this.namaPenerbit = namaPenerbit;
        this.alamatPenerbit = alamatPenerbit;
    }

    // Getter (dibutuhkan oleh Class Buku)
    public int getId() { return id; }
    public String getNamaPenerbit() { return namaPenerbit; }

    public void index() {
        System.out.println("SELECT * FROM " + TABLE + ";");
    }

    public void store() {
        System.out.println("INSERT INTO " + TABLE + " (id, namaPenerbit, alamatPenerbit) VALUES ("
                + id + ", '" + namaPenerbit + "', '" + alamatPenerbit + "');");
    }

    public void update() {
        System.out.println("UPDATE " + TABLE + " SET namaPenerbit='" + namaPenerbit
                + "', alamatPenerbit='" + alamatPenerbit + "' WHERE id=" + id + ";");
    }

    public void destroy() {
        System.out.println("DELETE FROM " + TABLE + " WHERE id=" + id + ";");
    }
}
