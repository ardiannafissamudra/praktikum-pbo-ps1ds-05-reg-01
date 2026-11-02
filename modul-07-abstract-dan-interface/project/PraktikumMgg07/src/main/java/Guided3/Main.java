/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Guided3;

public class Main {
    public static void main(String[]args){
        Payable.logTransaction("Sitem Pembayaran diinisialisasi");
        
        Payable[] items = new Payable[2];
        items[0] = new Invoice("RAMR DDR 5 16 GB", 2, 2000000);
        items[1] = new SalariedEmployee("Budi", 500000);
        
        for (Payable item : items){
            item.printReceipt();
        }
        Payable.logTransaction("Transaksi selesai diproses.");
    }
}