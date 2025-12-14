/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_5;


public class Games3 extends Produk3{
    // Property khusus Games (Soal No. 6) - tetap private
    private int waktuMain; // dalam jam
    private String platform; // Property baru untuk demonstrasi
    
    // Constructor untuk Soal No. 5 (hanya judul dan penulis)
    public Games3(String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = 0; // default value
        this.platform = "Multi-platform";
    }
    
    // Constructor untuk Soal No. 6 (dengan waktu main)
    public Games3(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
        this.platform = "Multi-platform";
    }
    
    // =========== SETTER DAN GETTER ===========
    
    // Getter dan Setter untuk waktuMain
    public int getWaktuMain() {
        return waktuMain;
    }
    
    public void setWaktuMain(int waktuMain) {
        if (waktuMain >= 0) {
            int waktuLama = this.waktuMain;
            this.waktuMain = waktuMain;
            System.out.println("✅ Waktu main berhasil diubah dari " + 
                             waktuLama + " menjadi " + waktuMain + " jam");
        } else {
            System.out.println("❌ Waktu main tidak boleh negatif");
        }
    }
    
    // Getter dan Setter untuk platform
    public String getPlatform() {
        return platform;
    }
    
    public void setPlatform(String platform) {
        if (platform != null && !platform.trim().isEmpty()) {
            this.platform = platform;
            System.out.println("✅ Platform berhasil diubah menjadi: " + platform);
        } else {
            System.out.println("❌ Platform tidak valid");
        }
    }
    
    // =========== METHOD KHUSUS GAMES ===========
    
    // Method untuk konversi ke menit
    public int getWaktuMainMenit() {
        return waktuMain * 60;
    }
    
    // Method untuk mengecek jika waktu main panjang
    public boolean isGamePanjang() {
        return waktuMain > 20;
    }
    
    // Method untuk mendapatkan rekomendasi berdasarkan waktu main
    public String getRekomendasiBerdasarkanWaktu() {
        if (waktuMain == 0) return "Belum diketahui";
        if (waktuMain < 10) return "Cocok untuk sesi bermain singkat";
        if (waktuMain < 30) return "Cocok untuk bermain di akhir pekan";
        return "Cocok untuk pengalaman bermain mendalam";
    }
    
    // Override method getInfoProduk - menggunakan getter dari superclass
    @Override
    public String getInfoProduk() {
        String info = super.getInfoProduk(); // Memanggil getInfoProduk() dari Produk
        
        info += "\nTipe: Game" +
                "\nPlatform: " + platform +
                "\nWaktu Main: " + waktuMain + " jam";
        
        if (waktuMain > 0) {
            info += " (" + getWaktuMainMenit() + " menit)" +
                    "\nGame Panjang: " + (isGamePanjang() ? "Ya" : "Tidak") +
                    "\nRekomendasi: " + getRekomendasiBerdasarkanWaktu();
        }
        
        return info;
    }
    
    // METHOD OVERRIDE - Menampilkan semua property
    @Override
    public String getAllProperties() {
        return super.getAllProperties() + 
               "\n\nProperty dari class Games:\n" +
               "6. waktuMain: " + waktuMain + " jam" +
               "\n7. platform: " + platform +
               "\n8. waktuMainMenit: " + getWaktuMainMenit() + " menit" +
               "\n9. gamePanjang: " + (isGamePanjang() ? "Ya" : "Tidak") +
               "\n10. rekomendasi: " + getRekomendasiBerdasarkanWaktu();
    }
    
    // Method khusus Games
    public String getRatingWaktu() {
        if (waktuMain == 0) return "Belum diketahui";
        if (waktuMain < 10) return "Pendek";
        if (waktuMain < 30) return "Sedang";
        return "Sangat Panjang";
    }
    
    // Override method setHarga khusus untuk Games
    @Override
    public void setHarga(double harga) {
        // Games bisa lebih mahal, tapi validasi khusus
        if (harga >= 0) {
            double hargaLama = getHarga();
            super.setHarga(harga);
            
            // Notifikasi jika harga berubah signifikan
            if (hargaLama > 0) {
                double persenPerubahan = ((harga - hargaLama) / hargaLama) * 100;
                if (Math.abs(persenPerubahan) > 50) {
                    System.out.println("⚠️  Perubahan harga signifikan: " + 
                                     String.format("%.1f", persenPerubahan) + "%");
                }
            }
        }
    }
    
    // Method untuk menghitung harga per jam bermain
    public double getHargaPerJam() {
        if (waktuMain > 0 && getHarga() > 0) {
            return getHarga() / waktuMain;
        }
        return 0;
    }
    
    // Method untuk menampilkan detail game
    public String getDetailGame() {
        // Menggunakan getter untuk mengakses property dari Produk
        return "Game: " + getJudul() + 
               "\nDeveloper: " + getPenulis() + 
               "\nPlatform: " + platform +
               "\nDurasi: " + waktuMain + " jam (" + getWaktuMainMenit() + " menit)" +
               "\nHarga: " + getHargaFormatted() +
               "\nHarga per Jam: Rp " + String.format("%,.2f", getHargaPerJam()) +
               "\nKategori: " + (isGamePanjang() ? "Game Panjang" : "Game Pendek/Sedang");
    }
}