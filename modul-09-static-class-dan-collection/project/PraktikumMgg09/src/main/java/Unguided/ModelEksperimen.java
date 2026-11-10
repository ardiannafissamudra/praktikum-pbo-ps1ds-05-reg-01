/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unguided;

public class ModelEksperimen implements Comparable<ModelEksperimen> {
    private String namaModel;
    private double akurasi;
    private int waktuTraining;
    
    // Static variable untuk menghitung jumlah eksperimen yang dibuat
    private static int jumlahEksperimen = 0;

    public ModelEksperimen(String namaModel, double akurasi, int waktuTraining) {
        this.namaModel = namaModel;
        this.akurasi = akurasi;
        this.waktuTraining = waktuTraining;
        jumlahEksperimen++; // Otomatis bertambah setiap objek baru diinstansiasi
    }

    public String getNamaModel() {
        return namaModel;
    }

    public double getAkurasi() {
        return akurasi;
    }

    public int getWaktuTraining() {
        return waktuTraining;
    }

    // Static method untuk mengambil nilai jumlah eksperimen
    public static int getJumlahEksperimen() {
        return jumlahEksperimen;
    }

    // Comparable default: Mengurutkan akurasi dari tertinggi ke terendah (descending)
    @Override
    public int compareTo(ModelEksperimen other) {
        return Double.compare(other.akurasi, this.akurasi);
    }

    @Override
    public String toString() {
        return "Model=" + namaModel + ", akurasi=" + akurasi + ", waktu=" + waktuTraining + " detik";
    }
}