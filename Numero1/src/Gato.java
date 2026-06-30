public class Gato extends Animal {

    private String raza;

    public Gato(String tipo, String raza) {
        super(tipo);
        this.raza = raza;
    }

    public String getRaza() {
        return raza;
    }

    public void hacerSonido() {
        super.hacerSonido();
        System.out.println("El gato de raza " + this.raza + " dice: ¡Miau!");
    }
}
