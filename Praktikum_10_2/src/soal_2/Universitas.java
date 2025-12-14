/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_2;


public class Universitas implements DataTampil{
    private String namaUniversitas;
    private String alamat;
    private String telepon;
    private String provinsi;
    private String negara;
    
    // Konstruktor default dengan data sesuai soal
    public Universitas() {
        this.namaUniversitas = "Universitas Suryakancana";
        this.alamat = "Pasir Gede";
        this.telepon = "08123-3210-3123";
        this.provinsi = "Jawa Barat";
        this.negara = "Indonesia";
    }
    
    // Getter dan Setter
    public String getNamaUniversitas() {
        return namaUniversitas;
    }
    
    public void setNamaUniversitas(String namaUniversitas) {
        this.namaUniversitas = namaUniversitas;
    }
    
    public String getAlamat() {
        return alamat;
    }
    
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
    
    public String getTelepon() {
        return telepon;
    }
    
    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }
    
    public String getProvinsi() {
        return provinsi;
    }
    
    public void setProvinsi(String provinsi) {
        this.provinsi = provinsi;
    }
    
    public String getNegara() {
        return negara;
    }
    
    public void setNegara(String negara) {
        this.negara = negara;
    }
    
    // Implementasi method dari interface DataTampil
    @Override
    public void tampilkanData() {
        // Menampilkan sesuai format yang diminta dalam soal
        System.out.println("+============================================+");
        System.out.println("|         Data Universitas Cianjur           |");
        System.out.println("+============================================+");
        System.out.printf("| %-18s : %-20s |\n", "Nama Universitas", namaUniversitas);
        System.out.printf("| %-18s : %-20s |\n", "Alamat", alamat);
        System.out.printf("| %-18s : %-20s |\n", "Telepon", telepon);
        System.out.printf("| %-18s : %-20s |\n", "Provinsi", provinsi);
        System.out.printf("| %-18s : %-20s |\n", "Negara", negara);
        System.out.println("+============================================+");
    }
    
    // Method alternatif untuk menampilkan data tanpa border
    public void tampilkanDataSederhana() {
        System.out.println("Data Universitas Cianjur");
        System.out.println("=".repeat(40));
        System.out.printf("%-18s : %s\n", "Nama Universitas", namaUniversitas);
        System.out.printf("%-18s : %s\n", "Alamat", alamat);
        System.out.printf("%-18s : %s\n", "Telepon", telepon);
        System.out.printf("%-18s : %s\n", "Provinsi", provinsi);
        System.out.printf("%-18s : %s\n", "Negara", negara);
        System.out.println("=".repeat(40));
    }
}