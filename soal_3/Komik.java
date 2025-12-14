/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_3;

public class Komik extends Produk{
    private int jumlahHalaman;
    
    // Constructor untuk Soal No. 5 (hanya judul dan penulis)
    public Komik(String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = 0; // default value
    }
    
    // Constructor untuk Soal No. 6 (dengan jumlah halaman)
    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }
    
    // Getter dan Setter untuk jumlahHalaman
    public int getJumlahHalaman() {
        return jumlahHalaman;
    }
    
    public void setJumlahHalaman(int jumlahHalaman) {
        if (jumlahHalaman > 0) {
            this.jumlahHalaman = jumlahHalaman;
        }
    }
    
    // Method untuk menghitung perkiraan waktu baca
    public int getPerkiraanWaktuBaca() {
        // Asumsi: 1 halaman = 2 menit
        return jumlahHalaman * 2;
    }
    
    // Override method getInfoProduk
    @Override
    public String getInfoProduk() {
        if (jumlahHalaman > 0) {
            return super.getInfoProduk() + 
                   "\nJumlah Halaman: " + jumlahHalaman + 
                   "\nPerkiraan Waktu Baca: " + getPerkiraanWaktuBaca() + " menit" +
                   "\nTipe: Komik";
        } else {
            return super.getInfoProduk() + "\nTipe: Komik";
        }
    }
    
    // METHOD OVERRIDE YANG BARU - Menampilkan semua property
    @Override
    public String getAllProperties() {
        return super.getAllProperties() + 
               "\n\nProperty dari class Komik:\n" +
               "3. jumlahHalaman: " + jumlahHalaman + 
               "\n4. perkiraanWaktuBaca: " + getPerkiraanWaktuBaca() + " menit" +
               "\n5. tipe: Komik";
    }
    
    // Method khusus Komik
    public String getSinopsisSingkat() {
        return "Komik '" + judul + "' karya " + penulis + 
               " terdiri dari " + jumlahHalaman + " halaman.";
    }
}