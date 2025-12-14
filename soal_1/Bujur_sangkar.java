/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_1;

/**
 *
 * @author intan
 */
public class Bujur_sangkar extends Bentuk{

    private double sisi;

    public Bujur_sangkar(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }

    @Override
    public String toString() {
        return "BujurSangkar (sisi=" + sisi + ")";
    }
}

    

