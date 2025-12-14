/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_3;


public class Produk {
    protected String judul;
    protected String penulis;
    
    // Constructor yang menerima parameter judul dan penulis
    public Produk(String judul, String penulis) {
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
    
    // Method baru untuk mendapatkan semua property (termasuk yang akan diturunkan)
    public String getAllProperties() {
        return "Property dari class Produk:\n" +
               "1. judul: " + judul + "\n" +
               "2. penulis: " + penulis;
    }
}