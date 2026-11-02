/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unguided;

public class Main {
    public static void main(String[] args) {
        
        ItemTransaksi.logKasir("Membuka transaksi baru untuk Pelanggan #042.");

        ItemTransaksi[] items = new ItemTransaksi[3];
        items[0] = new TiketReguler("Interstellar", 40000.0, 2, 3);
        items[1] = new TiketVIP("Dune: Part Two", 60000.0, 2, 25000.0);
        items[2] = new PaketSnack("Combo Popcorn Caramel + 2 Soda", 1, 55000.0);

        System.out.println("=== DAFTAR TRANSAKSI BIOSKOP ===");
        double grandTotal = 0;

        for (ItemTransaksi item : items) {
            item.cetakStruk(); 
            grandTotal += item.getNominalBayar();
        }

        System.out.println("-------------------------------------------------------------");
        System.out.println("TOTAL TRANSAKSI : Rp" + grandTotal);
        System.out.println("=============================================================");

        ItemTransaksi.logKasir("Transaksi #042 selesai diproses.");
    }
}