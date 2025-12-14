/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package soal_1;

/**
 *
 * @author intan
 */
public class Lingkaran extends Bentuk{

    private final double radius;

    public Lingkaran(double radius) {
        this.radius = radius;
    }

    @Override
    public double luas() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Lingkaran (r=" + radius + ")";
    }
}

    

