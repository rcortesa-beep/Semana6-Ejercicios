public class Main {
    public static void main(String[] args) {
        System.out.println("Figura Abstracta");

        Rectangulo rect = new Rectangulo("ARectangulo", 5.0, 4.0);
        System.out.println("Nombre: " + rect.getNombre());
        System.out.println("Area Rectangulo: " + rect.calcularArea());
        System.out.println("Perimetro Rectangulo: " + rect.calcularPerimetro());

        System.out.println();

        Circulo circ = new Circulo("ACirculo", 3.0);
        System.out.println("Nombre: " + circ.getNombre());
        System.out.printf("Area Circulo: %.2f\n", circ.calcularArea());
        System.out.printf("Perimetro Circulo: %.2f\n", circ.calcularPerimetro());

    }
}