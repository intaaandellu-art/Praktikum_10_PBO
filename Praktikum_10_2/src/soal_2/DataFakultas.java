/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_2;


public class DataFakultas implements DataTampil{
    private String namaFakultas;
    private String dekan;
    private String jurusan;
    private int jumlahMahasiswa;
    
    // Konstruktor
    public DataFakultas(String namaFakultas, String dekan, String jurusan, int jumlahMahasiswa) {
        this.namaFakultas = namaFakultas;
        this.dekan = dekan;
        this.jurusan = jurusan;
        this.jumlahMahasiswa = jumlahMahasiswa;
    }
    
    // Getter dan Setter
    public String getNamaFakultas() {
        return namaFakultas;
    }
    
    public void setNamaFakultas(String namaFakultas) {
        this.namaFakultas = namaFakultas;
    }
    
    public String getDekan() {
        return dekan;
    }
    
    public void setDekan(String dekan) {
        this.dekan = dekan;
    }
    
    public String getJurusan() {
        return jurusan;
    }
    
    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }
    
    public int getJumlahMahasiswa() {
        return jumlahMahasiswa;
    }
    
    public void setJumlahMahasiswa(int jumlahMahasiswa) {
        this.jumlahMahasiswa = jumlahMahasiswa;
    }
    
    // Implementasi method dari interface DataTampil
    @Override
    public void tampilkanData() {
        System.out.println("\nData Fakultas");
        System.out.println("=".repeat(40));
        System.out.printf("%-18s : %s\n", "Nama Fakultas", namaFakultas);
        System.out.printf("%-18s : %s\n", "Dekan", dekan);
        System.out.printf("%-18s : %s\n", "Jurusan", jurusan);
        System.out.printf("%-18s : %d orang\n", "Jumlah Mahasiswa", jumlahMahasiswa);
        System.out.println("=".repeat(40));
    }
}