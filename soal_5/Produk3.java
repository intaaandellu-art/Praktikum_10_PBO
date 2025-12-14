/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_5;


public class Produk3 {
     // Property diubah menjadi PRIVATE (hanya bisa diakses melalui getter/setter)
    private String judul;
    private String penulis;
    private String kodeProduk;  // Property baru untuk demonstrasi setter/getter
    private double harga;        // Property baru untuk demonstrasi setter/getter
    
    // Constructor yang menerima parameter judul dan penulis
    public Produk3(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
        this.kodeProduk = "PRD-" + System.currentTimeMillis(); // kode unik
        this.harga = 0.0; // default harga
    }
    
    // =========== SETTER DAN GETTER ===========
    
    // Getter untuk judul
    public String getJudul() {
        return judul;
    }
    
    // Setter untuk judul dengan validasi
    public void setJudul(String judul) {
        if (judul != null && !judul.trim().isEmpty()) {
            this.judul = judul;
            System.out.println(" Judul berhasil diubah menjadi: " + judul);
        } else {
            System.out.println(" Judul tidak valid! Tidak boleh kosong.");
        }
    }
    
    // Getter untuk penulis
    public String getPenulis() {
        return penulis;
    }
    
    // Setter untuk penulis dengan validasi
    public void setPenulis(String penulis) {
        if (penulis != null && !penulis.trim().isEmpty()) {
            this.penulis = penulis;
            System.out.println(" Penulis berhasil diubah menjadi: " + penulis);
        } else {
            System.out.println(" Penulis tidak valid! Tidak boleh kosong.");
        }
    }
    
    // Getter untuk kodeProduk (read-only, tidak ada setter publik)
    public String getKodeProduk() {
        return kodeProduk;
    }
    
    // Getter untuk harga
    public double getHarga() {
        return harga;
    }
    
    // Setter untuk harga dengan validasi
    public void setHarga(double harga) {
        if (harga >= 0) {
            this.harga = harga;
            System.out.println(" Harga berhasil diubah menjadi: Rp " + String.format("%,.2f", harga));
        } else {
            System.out.println(" Harga tidak valid! Harus lebih dari atau sama dengan 0.");
        }
    }
    
    // Setter untuk harga dengan parameter String (overloading)
    public void setHarga(String hargaStr) {
        try {
            double harga = Double.parseDouble(hargaStr);
            setHarga(harga);
        } catch (NumberFormatException e) {
            System.out.println(" Format harga tidak valid! Gunakan angka.");
        }
    }
    
    // Method khusus untuk memberikan diskon
    public void beriDiskon(double persenDiskon) {
        if (persenDiskon >= 0 && persenDiskon <= 100) {
            double hargaAwal = this.harga;
            this.harga = this.harga * (100 - persenDiskon) / 100;
            System.out.println(String.format("🎉 Diskon %.1f%% berhasil diberikan!", persenDiskon));
            System.out.println(String.format("   Harga awal: Rp %,.2f", hargaAwal));
            System.out.println(String.format("   Harga setelah diskon: Rp %,.2f", this.harga));
        } else {
            System.out.println(" Persen diskon harus antara 0-100%");
        }
    }
    
    // Method untuk mengecek apakah produk gratis
    public boolean isGratis() {
        return harga == 0;
    }
    
    // Method untuk mendapatkan harga dengan format yang bagus
    public String getHargaFormatted() {
        if (harga == 0) {
            return "Gratis";
        } else {
            return "Rp " + String.format("%,.2f", harga);
        }
    }
    
    // =========== METHOD LAINNYA ===========
    
    // Method getInfoProduk (akan di-override oleh subclass)
    public String getInfoProduk() {
        return "Judul: " + judul + 
               "\nPenulis: " + penulis +
               "\nKode Produk: " + kodeProduk +
               "\nHarga: " + getHargaFormatted();
    }
    
    // Method untuk menampilkan info
    public void tampilkanInfo() {
        System.out.println(getInfoProduk());
    }
    
    // Method untuk mendapatkan semua property
    public String getAllProperties() {
        return "Property dari class Produk:\n" +
               "1. judul: " + judul + 
               "\n2. penulis: " + penulis +
               "\n3. kodeProduk: " + kodeProduk +
               "\n4. harga: " + getHargaFormatted() +
               "\n5. gratis: " + (isGratis() ? "Ya" : "Tidak");
    }
    
    // Method untuk clone produk (demonstrasi setter/getter kompleks)
    public Produk3 cloneProduk() {
        Produk3 clone = new Produk3(this.judul, this.penulis);
        clone.setHarga(this.harga);
        // kodeProduk tidak di-clone karena harus unik
        return clone;
    }
}