/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unguided;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainEksperimen {
    public static void main(String[] args) {
        // Menyimpan data ke dalam List menggunakan generics
        List<ModelEksperimen> listModel = new ArrayList<>();

        listModel.add(new ModelEksperimen("Logistic Regression", 0.82, 12));
        listModel.add(new ModelEksperimen("Random Forest", 0.91, 45));
        listModel.add(new ModelEksperimen("SVM", 0.87, 60));
        listModel.add(new ModelEksperimen("KNN", 0.79, 5));
        listModel.add(new ModelEksperimen("Decision Tree", 0.84, 8));

        // 1. Menampilkan jumlah eksperimen menggunakan static method
        System.out.println("Jumlah eksperimen: " + ModelEksperimen.getJumlahEksperimen());

        // 2. Menampilkan daftar model diurutkan berdasarkan akurasi tertinggi (Comparable)
        Collections.sort(listModel);
        System.out.println("\nSorted by akurasi");
        listModel.forEach(System.out::println);

        // 3. Menampilkan daftar model diurutkan berdasarkan waktu training tercepat (Comparator)
        Collections.sort(listModel, new WaktuTrainingComparator());
        System.out.println("\nSorted by waktu training");
        listModel.forEach(System.out::println);

        // 4. Filtering model dengan akurasi minimal 0.85 (menggunakan Stream API & lambda)
        System.out.println("\nModel dengan akurasi minimal 0.85");
        listModel.stream()
                 .filter(m -> m.getAkurasi() >= 0.85)
                 .forEach(System.out::println);

        // 5. Pencarian model "KNN" (menggunakan Stream API, kembalikan null jika tidak ada)
        System.out.println("\nPencarian model KNN");
        ModelEksperimen hasilCari = listModel.stream()
                .filter(m -> m.getNamaModel().equalsIgnoreCase("KNN"))
                .findFirst()
                .orElse(null);
        System.out.println(hasilCari);
    }
}
