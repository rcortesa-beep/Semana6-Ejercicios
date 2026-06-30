public class Empleado {
    private String nombre;
    private String apellidos;
    private String puesto;

    public static final int horas_dia = 8;
    public static final double pago_hora = 15.0;

    public Empleado(String nombre, String apellidos, String puesto) {
        this.nombre = nombre;
        this.getApellidos(apellidos);
        this.puesto = puesto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void getApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void trabajar() {
        System.out.println(this.nombre + " " + this.apellidos + " esta trabajando en su puesto de " + this.puesto + ".");
    }

    public double calcularSalario() {
        int horasMensuales = horas_dia * 5 * 4;
        return horasMensuales * pago_hora;
    }
}
