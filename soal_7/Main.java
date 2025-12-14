/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_7;

/**
 *
 * @author intan
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== PENGUJIAN SOAL 7 (HIRARKI KENDARAAN) ===");
        
        Mobil mobil = new Mobil("MPV", "Kendaraan Keluarga", "Avanza", "Penumpang");
        Pesawat pesawat = new Pesawat("Jet", "Angkutan Udara", "Boeing 747", "Komersial");
        Kapal_Laut kapal = new Kapal_Laut("Tanker", "Angkutan Laut", "Queen Mary 2", "Kargo");

        System.out.println("--- Informasi Mobil ---");
        mobil.displayInformasi(); // Method override
        
        System.out.println("\n--- Informasi Pesawat ---");
        pesawat.displayInformasi(); // Method override
        
        System.out.println("\n--- Informasi Kapal Laut ---");
        kapal.displayInformasi(); // Method override
    }
}
    

