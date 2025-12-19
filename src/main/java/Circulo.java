public class Circulo extends Figura {
    //atributos
    private double radio;

    //constructor
    public Circulo(String nombre, String color, double radio){
        super(nombre, color);
        this.radio = radio;
    }
    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2); //math pow hace la potencia
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
}
