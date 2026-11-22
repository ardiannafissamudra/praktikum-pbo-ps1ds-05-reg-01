/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Guided6;

public class DemoFinally {
    public static void main(String[] args) {
        int x = 3;
        int[] arr = {10, 11, 12};
        try {
            System.out.println(arr[x]);
            System.out.println("tidak ada exception");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ada Exception");
            System.out.println(arr[x - 3]);
        } finally {
            System.out.println("program selesai");
        }
    }
}