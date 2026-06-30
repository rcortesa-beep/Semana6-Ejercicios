//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Figura");
        Figura figuraGenerica = new Figura("Figura");
        System.out.println("Nombre: " + figuraGenerica.getNombre());
        System.out.println("Area: " + figuraGenerica.calcularArea());
        System.out.println("Perimetro: " + figuraGenerica.calcularPerimetro());

        System.out.println("\nRectangulo");
        Rectangulo rectangulo = new Rectangulo("RRectangulo", 5.0, 3.0);
        System.out.println("Nombre: " + rectangulo.getNombre());
        System.out.println("Area: " + rectangulo.calcularArea());
        System.out.println("Perimetro: " + rectangulo.calcularPerimetro());

        System.out.println("\nCirculo");
        Circulo circulo = new Circulo("RCirculo", 4.0);
        System.out.println("Nombre: " + circulo.getNombre());
        System.out.printf("Area: %.2f\n", circulo.calcularArea());
        System.out.printf("Perimetro: %.2f\n", circulo.calcularPerimetro());
    }
}
