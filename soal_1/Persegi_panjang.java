/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_1;

/**
 *
 * @author intan
 */
public class Persegi_panjang extends Bentuk{

    private double panjang;
    private double lebar;

    public Persegi_panjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }

    @Override
    public String toString() {
        return "PersegiPanjang (p=" + panjang + ", l=" + lebar + ")";
    }
}


