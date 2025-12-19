public class Triangulo extends Figura{
    //atributos
    private double lado1;
    private double lado2;
    private double lado3;

    //constructor
    public Triangulo (String nombre, String color, double lado1, double lado2, double lado3){
        super(nombre, color);
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }
    //metodos
    @Override
    public double calcularArea() {
        double suma = (lado1 + lado2 + lado3) / 2;
        return Math.sqrt(suma * (suma - lado1) * (suma - lado2) * (suma - lado3)); //formula de herón
    }

    @Override
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }

}
