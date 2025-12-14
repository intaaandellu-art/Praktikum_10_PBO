/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_4;


public class Games2 extends Produk2{
    // Property khusus Games (Soal No. 6) - tetap private
    private int waktuMain; // dalam jam
    
    // Constructor untuk Soal No. 5 (hanya judul dan penulis)
    public Games2(String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = 0; // default value
    }
    
    // Constructor untuk Soal No. 6 (dengan waktu main)
    public Games2(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }
    
    // Getter dan Setter untuk waktuMain
    public int getWaktuMain() {
        return waktuMain;
    }
    
    public void setWaktuMain(int waktuMain) {
        if (waktuMain >= 0) {
            this.waktuMain = waktuMain;
        }
    }
    
    // Method untuk konversi ke menit
    public int getWaktuMainMenit() {
        return waktuMain * 60;
    }
    
    // Method untuk mengecek jika waktu main panjang
    public boolean isGamePanjang() {
        return waktuMain > 20;
    }
    
    // Override method getInfoProduk - menggunakan getter dari superclass
    @Override
    public String getInfoProduk() {
        if (waktuMain > 0) {
            return super.getInfoProduk() + 
                   "\nWaktu Main: " + waktuMain + " jam" +
                   "\n(" + getWaktuMainMenit() + " menit)" +
                   "\nGame Panjang: " + (isGamePanjang() ? "Ya" : "Tidak") +
                   "\nTipe: Game";
        } else {
            return super.getInfoProduk() + "\nTipe: Game";
        }
    }
    
    // METHOD OVERRIDE - Menampilkan semua property (menggunakan getter)
    @Override
    public String getAllProperties() {
        return super.getAllProperties() + 
               "\n\nProperty dari class Games:\n" +
               "3. waktuMain: " + waktuMain + " jam" +
               "\n4. waktuMainMenit: " + getWaktuMainMenit() + " menit" +
               "\n5. gamePanjang: " + (isGamePanjang() ? "Ya" : "Tidak") +
               "\n6. ratingWaktu: " + getRatingWaktu() +
               "\n7. tipe: Game";
    }
    
    // Method khusus Games - menggunakan getter untuk mengakses property dari superclass
    public String getRatingWaktu() {
        if (waktuMain == 0) return "Belum diketahui";
        if (waktuMain < 10) return "Pendek";
        if (waktuMain < 30) return "Sedang";
        return "Sangat Panjang";
    }
    
    // Method baru untuk menampilkan detail game
    public String getDetailGame() {
        // Menggunakan getter untuk mengakses property dari Produk
        return "Game: " + getJudul() + 
               "\nDeveloper: " + getPenulis() + 
               "\nDurasi: " + waktuMain + " jam (" + getWaktuMainMenit() + " menit)" +
               "\nKategori: " + (isGamePanjang() ? "Game Panjang" : "Game Pendek/Sedang");
    }
}