package models;

public class Circulo extends Forma{

    public Circulo(double raio){
        this.raio=raio;
    }
    private double raio;
    @Override
    public double calcularArea() {
        return raio*raio*Math.PI;
    }

    @Override
    public void desennhar() {
        System.out.println("\n esta sendo desenhado um circulo \n o raio: "+this.raio+"\n area: ");
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }
}
