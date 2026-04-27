package models;

public class Quadrado extends Forma{

    public Quadrado(double lado) {
        this.lado = lado;
    }

    private double lado;

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return this.lado*this.lado;
    }

    @Override
    public void desennhar() {
        System.out.println("\n desenhando um quadrado \n lado de tamanho: "+lado+"\n area: ");
    }
}
