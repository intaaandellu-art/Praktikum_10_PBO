/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_6;


public class Komik4 extends Produk4{
    private int jumlahHalaman;
    private String ISBN;
    
    public Komik4(String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = 0;
        this.ISBN = generateISBN();
    }
    
    public Komik4(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
        this.ISBN = generateISBN();
    }
    
    private String generateISBN() {
        return "ISBN-" + (int)(Math.random() * 1000000);
    }
    
    // =========== IMPLEMENTASI ABSTRACT METHODS ===========
    
    @Override
    public String getInfoProduk() {
        String info = "Judul: " + getJudul() + 
                     "\nPenulis: " + getPenulis() +
                     "\nKode Produk: " + getKodeProduk() +
                     "\nHarga: " + getHargaFormatted() +
                     "\nTipe: " + getTipeProduk() +
                     "\nISBN: " + ISBN +
                     "\nJumlah Halaman: " + jumlahHalaman;
        
        if (jumlahHalaman > 0) {
            info += "\nPerkiraan Waktu Baca: " + getPerkiraanWaktuBaca() + " menit" +
                    "\nKategori: " + getKategoriBerdasarkanHalaman();
        }
        
        return info;
    }
    
    @Override
    public String getTipeProduk() {
        return "Komik";
    }
    
    @Override
    public double hitungHargaDiskon(double persenDiskon) {
        double hargaAwal = getHarga();
        // Komik mendapat diskon tambahan 5% jika jumlah halaman > 150
        double diskonTambahan = (jumlahHalaman > 150) ? 5 : 0;
        double totalDiskon = persenDiskon + diskonTambahan;
        
        if (totalDiskon > 50) {
            totalDiskon = 50; // Maksimal diskon 50%
        }
        
        return hargaAwal * (100 - totalDiskon) / 100;
    }
    
    @Override
    public Produk4 cloneProduk() {
        Komik4 clone = new Komik4(getJudul(), getPenulis(), jumlahHalaman);
        clone.setHarga(getHarga());
        return clone;
    }
    
    // =========== METHOD KHUSUS KOMIK ===========
    
    public int getJumlahHalaman() {
        return jumlahHalaman;
    }
    
    public void setJumlahHalaman(int jumlahHalaman) {
        if (jumlahHalaman > 0) {
            int halamanLama = this.jumlahHalaman;
            this.jumlahHalaman = jumlahHalaman;
            System.out.println("✅ Jumlah halaman berhasil diubah dari " + 
                             halamanLama + " menjadi " + jumlahHalaman + " halaman");
        } else {
            System.out.println("❌ Jumlah halaman harus lebih dari 0");
        }
    }
    
    public String getISBN() {
        return ISBN;
    }
    
    public int getPerkiraanWaktuBaca() {
        return jumlahHalaman * 2;
    }
    
    public String getKategoriBerdasarkanHalaman() {
        if (jumlahHalaman == 0) return "Belum diketahui";
        if (jumlahHalaman < 100) return "Komik Pendek";
        if (jumlahHalaman < 300) return "Komik Sedang";
        return "Komik Panjang";
    }
    
    @Override
    public String getAllProperties() {
        return super.getAllProperties() + 
               "\n\nProperty dari class Komik:\n" +
               "6. jumlahHalaman: " + jumlahHalaman +
               "\n7. ISBN: " + ISBN +
               "\n8. perkiraanWaktuBaca: " + getPerkiraanWaktuBaca() + " menit" +
               "\n9. kategori: " + getKategoriBerdasarkanHalaman();
    }
    
    public String getSinopsisSingkat() {
        return "Komik '" + getJudul() + "' karya " + getPenulis() + 
               " (" + ISBN + ")" +
               " terdiri dari " + jumlahHalaman + " halaman.";
    }
    
    @Override
    public void setHarga(double harga) {
        if (harga <= 1000000) {
            super.setHarga(harga);
        } else {
            System.out.println("❌ Harga komik tidak boleh lebih dari Rp 1.000.000");
        }
    }
    
    public double getHargaPerHalaman() {
        if (jumlahHalaman > 0 && getHarga() > 0) {
            return getHarga() / jumlahHalaman;
        }
        return 0;
    }
}