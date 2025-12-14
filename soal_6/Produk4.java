/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_6;

public abstract class Produk4 {
    private String judul;
    private String penulis;
    private String kodeProduk;
    private double harga;
    
    // Constructor yang menerima parameter judul dan penulis
    public Produk4(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
        this.kodeProduk = "PRD-" + System.currentTimeMillis();
        this.harga = 0.0;
    }
    
    // =========== SETTER DAN GETTER ===========
    
    public String getJudul() {
        return judul;
    }
    
    public void setJudul(String judul) {
        if (judul != null && !judul.trim().isEmpty()) {
            this.judul = judul;
            System.out.println("✅ Judul berhasil diubah menjadi: " + judul);
        } else {
            System.out.println("❌ Judul tidak valid! Tidak boleh kosong.");
        }
    }
    
    public String getPenulis() {
        return penulis;
    }
    
    public void setPenulis(String penulis) {
        if (penulis != null && !penulis.trim().isEmpty()) {
            this.penulis = penulis;
            System.out.println("✅ Penulis berhasil diubah menjadi: " + penulis);
        } else {
            System.out.println("❌ Penulis tidak valid! Tidak boleh kosong.");
        }
    }
    
    public String getKodeProduk() {
        return kodeProduk;
    }
    
    public double getHarga() {
        return harga;
    }
    
    public void setHarga(double harga) {
        if (harga >= 0) {
            this.harga = harga;
            System.out.println("✅ Harga berhasil diubah menjadi: Rp " + String.format("%,.2f", harga));
        } else {
            System.out.println("❌ Harga tidak valid! Harus lebih dari atau sama dengan 0.");
        }
    }
    
    public void setHarga(String hargaStr) {
        try {
            double harga = Double.parseDouble(hargaStr);
            setHarga(harga);
        } catch (NumberFormatException e) {
            System.out.println("❌ Format harga tidak valid! Gunakan angka.");
        }
    }
    
    // =========== ABSTRACT METHODS ===========
    
    // Abstract method yang harus diimplementasikan oleh subclass
    public abstract String getInfoProduk();
    
    public abstract String getTipeProduk();
    
    public abstract double hitungHargaDiskon(double persenDiskon);
    
    // =========== CONCRETE METHODS ===========
    
    public void beriDiskon(double persenDiskon) {
        if (persenDiskon >= 0 && persenDiskon <= 100) {
            double hargaAwal = this.harga;
            this.harga = hitungHargaDiskon(persenDiskon);
            System.out.println(String.format("🎉 Diskon %.1f%% berhasil diberikan!", persenDiskon));
            System.out.println(String.format("   Harga awal: Rp %,.2f", hargaAwal));
            System.out.println(String.format("   Harga setelah diskon: Rp %,.2f", this.harga));
        } else {
            System.out.println("❌ Persen diskon harus antara 0-100%");
        }
    }
    
    public boolean isGratis() {
        return harga == 0;
    }
    
    public String getHargaFormatted() {
        if (harga == 0) {
            return "Gratis";
        } else {
            return "Rp " + String.format("%,.2f", harga);
        }
    }
    
    public void tampilkanInfo() {
        System.out.println(getInfoProduk());
    }
    
    public String getAllProperties() {
        return "Property dari class Produk:\n" +
               "1. judul: " + judul + 
               "\n2. penulis: " + penulis +
               "\n3. kodeProduk: " + kodeProduk +
               "\n4. harga: " + getHargaFormatted() +
               "\n5. gratis: " + (isGratis() ? "Ya" : "Tidak");
    }
    
    // Abstract method untuk clone
    public abstract Produk4 cloneProduk();
    
    // Final method - tidak bisa dioverride
    public final String getInfoDasar() {
        return "Produk: " + judul + " | " + penulis + " | " + getHargaFormatted();
    }
    
    // Static method
    public static String getInfoToko() {
        return "Toko Produk Digital - Semua produk memiliki garansi kualitas";
    }
}