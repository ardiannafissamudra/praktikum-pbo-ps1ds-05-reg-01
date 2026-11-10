/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unguided;

import java.util.Comparator;

public class WaktuTrainingComparator implements Comparator<ModelEksperimen> {
    @Override
    public int compare(ModelEksperimen m1, ModelEksperimen m2) {
        // Mengurutkan waktu training dari yang tercepat ke terlama (ascending)
        return Integer.compare(m1.getWaktuTraining(), m2.getWaktuTraining());
    }
}