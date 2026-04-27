package models;

public class Triangulo extends Forma{
    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    private double base, altura;

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base*altura/2;
    }

    @Override
    public void desennhar() {
        System.out.println("\n desenhando um triangulo \n base: "+this.base+"\n altura: "+this.altura+"\n Area : ");
    }
}
