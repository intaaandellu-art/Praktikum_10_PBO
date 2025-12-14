/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_7;

/**
 *
 * @author intan
 */
public class Mobil extends Kendaraan{
    private String nama;
    private String jenis;

    public Mobil(String model, String informasi, String nama, String jenis) {
        super(model, informasi);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void displayInformasi() {
        super.displayInformasi();
        System.out.println("Nama Mobil: " + nama);
        System.out.println("Jenis Mobil: " + jenis);
    }
}

