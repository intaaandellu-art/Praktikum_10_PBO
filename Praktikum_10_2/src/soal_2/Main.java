/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_2;

public class Main{
    public static void main(String[] args) {
        interface TampilData {
            void tampilkan();
        }
        
        // Kelas yang mengimplementasikan interface
        class DataUniv implements TampilData {
            @Override
            public void tampilkan() {
                System.out.println("| Data Universitas Cianjur                    |");
                System.out.println("|---------------------------------------------|");
                System.out.println("| Nama Universitas    : Universitas Suryakancana |");
                System.out.println("| Alamat              : Pasir Gede              |");
                System.out.println("| Telepon             : 08123-3210-3123         |");
                System.out.println("| Provinsi            : Jawa Barat              |");
                System.out.println("| Negara              : Indonesia               |");
                System.out.println("|---------------------------------------------|");
            }
        }
        
        System.out.println("+=============================================+");
        System.out.println("|  Program Interface - Data Universitas      |");
        System.out.println("+=============================================+\n");
        
        // Membuat objek dan menampilkan data
        TampilData data = new DataUniv();
        data.tampilkan();
        
        System.out.println("\nProgram ini menggunakan interface 'TampilData'");
        System.out.println("yang diimplementasikan oleh kelas 'DataUniv'.");
    }
}