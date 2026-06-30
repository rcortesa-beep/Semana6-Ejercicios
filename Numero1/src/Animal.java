public class Animal {

    private String tipo;

    public Animal(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void hacerSonido() {
        System.out.println("El " + this.tipo + " emite un sonido genérico.");
    }
}
