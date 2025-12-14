/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_4;

public class Produk2 {
    // Property diubah menjadi PRIVATE (hanya bisa diakses melalui getter/setter)
    private String judul;
    private String penulis;
    
    // Constructor yang menerima parameter judul dan penulis
    public Produk2(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
    
    // Getter dan Setter
    public String getJudul() {
        return judul;
    }
    
    public void setJudul(String judul) {
        this.judul = judul;
    }
    
    public String getPenulis() {
        return penulis;
    }
    
    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    
    // Method getInfoProduk (akan di-override oleh subclass)
    public String getInfoProduk() {
        return "Judul: " + judul + "\nPenulis: " + penulis;
    }
    
    // Method untuk menampilkan info
    public void tampilkanInfo() {
        System.out.println(getInfoProduk());
    }
    
    // Method untuk mendapatkan semua property
    public String getAllProperties() {
        return "Property dari class Produk:\n" +
               "1. judul: " + judul + "\n" +
               "2. penulis: " + penulis;
    }
}