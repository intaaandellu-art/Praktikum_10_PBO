/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_4;


public class Komik2 extends Produk2{
    // Property khusus Komik (Soal No. 6) - tetap private
    private int jumlahHalaman;
    
    // Constructor untuk Soal No. 5 (hanya judul dan penulis)
    public Komik2(String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = 0; // default value
    }
    
    // Constructor untuk Soal No. 6 (dengan jumlah halaman)
    public Komik2(String judul, String penulis, int jumlahHalaman) {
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
    
    // Override method getInfoProduk - menggunakan getter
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
    
    // METHOD OVERRIDE - Menampilkan semua property (menggunakan getter)
    @Override
    public String getAllProperties() {
        return super.getAllProperties() + 
               "\n\nProperty dari class Komik:\n" +
               "3. jumlahHalaman: " + jumlahHalaman + 
               "\n4. perkiraanWaktuBaca: " + getPerkiraanWaktuBaca() + " menit" +
               "\n5. tipe: Komik";
    }
    
    // Method khusus Komik - menggunakan getter untuk mengakses property dari superclass
    public String getSinopsisSingkat() {
        // Menggunakan getter untuk mengakses property judul dan penulis dari Produk
        return "Komik '" + getJudul() + "' karya " + getPenulis() + 
               " terdiri dari " + jumlahHalaman + " halaman.";
    }
}