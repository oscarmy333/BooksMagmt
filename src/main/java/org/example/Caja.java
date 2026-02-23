package org.example;

public class Caja extends Volumen {
    private double peso;

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public Caja(double x, double y, double z, double peso) {
        super(x, y, z);
        this.peso = peso;
    }

    public double getVolumen() {
        return this.x * this.y * this.z;
    }

    public Volumen getVolumenHueco() {
        return new Volumen(this.x * 1.15, this.y * 1.15, this.z * 1.15);
    }
}
