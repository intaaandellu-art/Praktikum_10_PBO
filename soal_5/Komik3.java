/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_5;


public class Komik3 extends Produk3{
    // Property khusus Komik (Soal No. 6) - tetap private
    private int jumlahHalaman;
    private String ISBN; // Property baru untuk demonstrasi
    
    // Constructor untuk Soal No. 5 (hanya judul dan penulis)
    public Komik3(String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = 0; // default value
        this.ISBN = generateISBN();
    }
    
    // Constructor untuk Soal No. 6 (dengan jumlah halaman)
    public Komik3(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
        this.ISBN = generateISBN();
    }
    
    // Method private untuk generate ISBN
    private String generateISBN() {
        return "ISBN-" + (int)(Math.random() * 1000000);
    }
    
    // =========== SETTER DAN GETTER ===========
    
    // Getter dan Setter untuk jumlahHalaman
    public int getJumlahHalaman() {
        return jumlahHalaman;
    }
    
    public void setJumlahHalaman(int jumlahHalaman) {
        if (jumlahHalaman > 0) {
            int halamanLama = this.jumlahHalaman;
            this.jumlahHalaman = jumlahHalaman;
            System.out.println(" Jumlah halaman berhasil diubah dari " + 
                             halamanLama + " menjadi " + jumlahHalaman + " halaman");
        } else {
            System.out.println(" Jumlah halaman harus lebih dari 0");
        }
    }
    
    // Getter untuk ISBN (read-only)
    public String getISBN() {
        return ISBN;
    }
    
    // =========== METHOD KHUSUS KOMIK ===========
    
    // Method untuk menghitung perkiraan waktu baca
    public int getPerkiraanWaktuBaca() {
        // Asumsi: 1 halaman = 2 menit
        return jumlahHalaman * 2;
    }
    
    // Method untuk menentukan kategori berdasarkan jumlah halaman
    public String getKategoriBerdasarkanHalaman() {
        if (jumlahHalaman == 0) return "Belum diketahui";
        if (jumlahHalaman < 100) return "Komik Pendek";
        if (jumlahHalaman < 300) return "Komik Sedang";
        return "Komik Panjang";
    }
    
    // Override method getInfoProduk - menggunakan getter dari superclass
    @Override
    public String getInfoProduk() {
        String info = super.getInfoProduk(); // Memanggil getInfoProduk() dari Produk
        
        info += "\nTipe: Komik" +
                "\nISBN: " + ISBN +
                "\nJumlah Halaman: " + jumlahHalaman;
        
        if (jumlahHalaman > 0) {
            info += "\nPerkiraan Waktu Baca: " + getPerkiraanWaktuBaca() + " menit" +
                    "\nKategori: " + getKategoriBerdasarkanHalaman();
        }
        
        return info;
    }
    
    // METHOD OVERRIDE - Menampilkan semua property
    @Override
    public String getAllProperties() {
        return super.getAllProperties() + 
               "\n\nProperty dari class Komik:\n" +
               "6. jumlahHalaman: " + jumlahHalaman +
               "\n7. ISBN: " + ISBN +
               "\n8. perkiraanWaktuBaca: " + getPerkiraanWaktuBaca() + " menit" +
               "\n9. kategori: " + getKategoriBerdasarkanHalaman();
    }
    
    // Method khusus Komik - menggunakan getter untuk mengakses property dari superclass
    public String getSinopsisSingkat() {
        // Menggunakan getter untuk mengakses property judul dan penulis dari Produk
        return "Komik '" + getJudul() + "' karya " + getPenulis() + 
               " (" + getISBN() + ")" +
               " terdiri dari " + jumlahHalaman + " halaman.";
    }
    
    // Override method setHarga khusus untuk Komik
    @Override
    public void setHarga(double harga) {
        // Komik tidak boleh lebih mahal dari 1 juta
        if (harga <= 1000000) {
            super.setHarga(harga);
        } else {
            System.out.println(" Harga komik tidak boleh lebih dari Rp 1.000.000");
        }
    }
    
    // Method untuk menghitung harga per halaman
    public double getHargaPerHalaman() {
        if (jumlahHalaman > 0 && getHarga() > 0) {
            return getHarga() / jumlahHalaman;
        }
        return 0;
    }
}