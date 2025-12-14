/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_1;

/**
 *
 * @author intan
 */
public class Main {
    public static void main(String[] args) {
        Bentuk[] arr = new Bentuk[] {
            new Persegi_panjang(5, 3),
            new Bujur_sangkar(4),
            new Segitiga(6, 4),
            new Lingkaran(3)
        };

        System.out.println("=== Polymorphism: Bentuk -> luas() ===");
        for (int i = 0; i < arr.length; i++) {
            System.out.println((i+1) + ". " + arr[i].toString());
            arr[i].tampilkanLuas();
            System.out.println();
        }
    }
}

