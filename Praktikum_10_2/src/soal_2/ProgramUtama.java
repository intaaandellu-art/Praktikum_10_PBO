/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soal_2;

public class ProgramUtama {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("PROGRAM MENAMPILKAN DATA DENGAN INTERFACE\n");
        System.out.println("Soal No. 2: Buatlah program yang menerapkan interface");
        System.out.println("            untuk menampilkan data sebagai berikut:\n");
        
        // Membuat objek Universitas dengan data sesuai soal
        Universitas univCianjur = new Universitas();
        
        System.out.println("=== OUTPUT PROGRAM ===");
        System.out.println("\nImplementasi dengan Interface:");
        
        // Menggunakan interface untuk menampilkan data
        DataTampil data = univCianjur;  // Polimorfisme
        data.tampilkanData();
        
        // Menampilkan informasi tentang implementasi
        System.out.println("\n\n=== PENJELASAN ===");
        System.out.println("1. Interface 'DataTampil' mendefinisikan method 'tampilkanData()'");
        System.out.println("2. Kelas 'Universitas' mengimplementasikan interface tersebut");
        System.out.println("3. Objek 'univCianjur' dibuat dengan data sesuai soal:");
        System.out.println("   - Nama Universitas: Universitas Suryakancana");
        System.out.println("   - Alamat: Pasir Gede, Cianjur");
        System.out.println("   - Telepon: 08123-3210-3123");
        System.out.println("   - Provinsi: Jawa Barat");
        System.out.println("   - Negara: Indonesia");
        
        // Demonstrasi penggunaan getter
        System.out.println("\n=== DATA DIACCESS MENGGUNAKAN GETTER ===");
        System.out.println("Nama Universitas: " + univCianjur.getNamaUniversitas());
        System.out.println("Alamat          : " + univCianjur.getAlamat());
        System.out.println("Telepon         : " + univCianjur.getTelepon());
        System.out.println("Provinsi        : " + univCianjur.getProvinsi());
        System.out.println("Negara          : " + univCianjur.getNegara());
    }
    
}