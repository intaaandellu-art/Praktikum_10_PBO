/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_7;

/**
 *
 * @author intan
 */
public class Kendaraan {
    protected String model;
    protected String informasi;

    public Kendaraan(String model, String informasi) {
        this.model = model;
        this.informasi = informasi;
    }

    public void displayInformasi() {
        System.out.println("Model Kendaraan: " + model);
        System.out.println("Informasi Umum: " + informasi);
    }
}

