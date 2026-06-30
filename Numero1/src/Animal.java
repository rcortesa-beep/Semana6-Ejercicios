abstract class Animal {
    private String tipo;

    public Animal(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }
    public void hacerSonido() {
        System.out.println("El " + this.tipo + " inicia la preparacion para hacer un sonido...");
    }
}
