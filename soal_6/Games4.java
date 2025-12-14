/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_6;


public class Games4 extends Produk4{
    private int waktuMain;
    private String platform;
    
    public Games4(String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = 0;
        this.platform = "Multi-platform";
    }
    
    public Games4(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
        this.platform = "Multi-platform";
    }
    
    // =========== IMPLEMENTASI ABSTRACT METHODS ===========
    
    @Override
    public String getInfoProduk() {
        String info = "Judul: " + getJudul() + 
                     "\nPenulis: " + getPenulis() +
                     "\nKode Produk: " + getKodeProduk() +
                     "\nHarga: " + getHargaFormatted() +
                     "\nTipe: " + getTipeProduk() +
                     "\nPlatform: " + platform +
                     "\nWaktu Main: " + waktuMain + " jam";
        
        if (waktuMain > 0) {
            info += " (" + getWaktuMainMenit() + " menit)" +
                    "\nGame Panjang: " + (isGamePanjang() ? "Ya" : "Tidak") +
                    "\nRekomendasi: " + getRekomendasiBerdasarkanWaktu();
        }
        
        return info;
    }
    
    @Override
    public String getTipeProduk() {
        return "Game";
    }
    
    @Override
    public double hitungHargaDiskon(double persenDiskon) {
        double hargaAwal = getHarga();
        // Game mendapat diskon tambahan 10% jika waktu main > 40 jam
        double diskonTambahan = (waktuMain > 40) ? 10 : 0;
        double totalDiskon = persenDiskon + diskonTambahan;
        
        if (totalDiskon > 70) {
            totalDiskon = 70; // Maksimal diskon 70% untuk game
        }
        
        return hargaAwal * (100 - totalDiskon) / 100;
    }
    
    /**
     *
     * @return
     */
    @Override
    public Produk4 cloneProduk() {
        Games4 clone = new Games4(getJudul(), getPenulis(), waktuMain);
        clone.setHarga(getHarga());
        clone.setPlatform(platform);
        return clone;
    }
    
    // =========== METHOD KHUSUS GAMES ===========
    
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
    
    public int getWaktuMainMenit() {
        return waktuMain * 60;
    }
    
    public boolean isGamePanjang() {
        return waktuMain > 20;
    }
    
    public String getRekomendasiBerdasarkanWaktu() {
        if (waktuMain == 0) return "Belum diketahui";
        if (waktuMain < 10) return "Cocok untuk sesi bermain singkat";
        if (waktuMain < 30) return "Cocok untuk bermain di akhir pekan";
        return "Cocok untuk pengalaman bermain mendalam";
    }
    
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
    
    public String getRatingWaktu() {
        if (waktuMain == 0) return "Belum diketahui";
        if (waktuMain < 10) return "Pendek";
        if (waktuMain < 30) return "Sedang";
        return "Sangat Panjang";
    }
    
    @Override
    public void setHarga(double harga) {
        if (harga >= 0) {
            double hargaLama = getHarga();
            super.setHarga(harga);
            
            if (hargaLama > 0) {
                double persenPerubahan = ((harga - hargaLama) / hargaLama) * 100;
                if (Math.abs(persenPerubahan) > 50) {
                    System.out.println("⚠️  Perubahan harga signifikan: " + 
                                     String.format("%.1f", persenPerubahan) + "%");
                }
            }
        }
    }
    
    public double getHargaPerJam() {
        if (waktuMain > 0 && getHarga() > 0) {
            return getHarga() / waktuMain;
        }
        return 0;
    }
    
    public String getDetailGame() {
        return "Game: " + getJudul() + 
               "\nDeveloper: " + getPenulis() + 
               "\nPlatform: " + platform +
               "\nDurasi: " + waktuMain + " jam (" + getWaktuMainMenit() + " menit)" +
               "\nHarga: " + getHargaFormatted() +
               "\nHarga per Jam: Rp " + String.format("%,.2f", getHargaPerJam()) +
               "\nKategori: " + (isGamePanjang() ? "Game Panjang" : "Game Pendek/Sedang");
    }
}