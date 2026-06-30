public class Main {
    public static void main(String[] args) {

        System.out.println("Animal");
        Animal leon = new Animal("León");
        leon.hacerSonido();

        System.out.println("\nGato");
        Gato miGato = new Gato("Felino", "Persa");
        miGato.hacerSonido();
    }
}