public class Figura {
    //atributos
    protected String nombre;
    protected String color;

    //constructor
    public Figura(String nombre, String color) {
        this.nombre = nombre;
        this.color = color;
    }
    //métodos
    //metodo para calcular area
    public double calcularArea(){
        return 0;
    }

    public double calcularPerimetro() {
        return 0;
    }
    public void mostrarInfo() {
        System.out.println("figura: " + nombre);
        System.out.println("color: " + color);
    }

}
