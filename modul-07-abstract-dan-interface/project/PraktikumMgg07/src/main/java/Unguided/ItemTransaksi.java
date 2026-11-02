/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unguided;

public interface ItemTransaksi {
    double getNominalBayar();
    String getNamaTransaksi();

    default void cetakStruk() {
        System.out.println("- " + getNamaTransaksi() + " | Total: Rp" + getNominalBayar());
    }

    static void logKasir(String pesan) {
        System.out.println("[LOG SISTEM KASIR] " + pesan);
    }
}
