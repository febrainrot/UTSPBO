package com.mycompany.utspbo;

public class UTSPBO {
    public static void main(String[] args) {

        // ===== OBJECT USER =====
        User objUser = new User(1, "azfebryan020207@mail.com", "password123");
        System.out.println("=== USER ===");
        objUser.index();
        objUser.store();
        objUser.update();
        objUser.destroy();

        System.out.println();

        // ===== OBJECT PENERBIT =====
        Penerbit penerbit = new Penerbit(1, "Gramedia", "Jakarta");
        System.out.println("=== PENERBIT ===");
        penerbit.index();
        penerbit.store();
        penerbit.update();
        penerbit.destroy();

        System.out.println();

        // ===== OBJECT BUKU =====
        Buku buku = new Buku(1, "Pemrograman Java", "Ahmad Zainal", 2024, penerbit);
        System.out.println("=== BUKU ===");
        buku.index();
        buku.store();
        buku.update();
        buku.destroy();
    }
}