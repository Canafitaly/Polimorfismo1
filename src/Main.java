import models.Circulo;
import models.Forma;
import models.Quadrado;
import models.Triangulo;

void main() {
    ArrayList<Forma> listadeformas=new ArrayList<Forma>();
    listadeformas.add(new Circulo(12));
    listadeformas.add(new Quadrado(45));
    listadeformas.add(new Triangulo(12,34));


    for(int i=0;i<listadeformas.size(); i++){
        listadeformas.get(i).desennhar();
        System.out.println(listadeformas.get(i).calcularArea());
    }

}
