// Clase principal
public class Main {

    public static void main(String[] args) {

        // Array de figuras (polimorfismo)
        Figura[] figuras = new Figura[4];

        figuras[0] = new Circulo("circulo", "rojo", 5);
        figuras[1] = new Rectangulo("rectangulo", "azul", 4, 6);
        figuras[2] = new Triangulo("triangulo", "verde", 3, 4, 5);
        figuras[3] = new Cuadrado("cuadrado", "morado", 4);

        double areaTotal = 0;
        double perimetroTotal = 0;

        // Recorremos el array
        for (Figura figura : figuras) {
            figura.mostrarInfo();
            System.out.println("area: " + figura.calcularArea());
            System.out.println("perímetro: " + figura.calcularPerimetro());
            System.out.println("-------------------------");

            areaTotal += figura.calcularArea();
            perimetroTotal += figura.calcularPerimetro();
        }

        System.out.println("Área total: " + areaTotal);
        System.out.println("Perímetro total: " + perimetroTotal);
    }
}
