public class Main {
    public static void main(String[] args) {
        EmpleadoRH reclutador = new EmpleadoRH("Ana", "Martinez", "Especialista de RH");

        Empleado candidato = new Empleado("Carlos", "Gomez", "Desarrollador Java");

        reclutador.contratarEmpleado(candidato);

        System.out.println("\nSalarios");
        reclutador.trabajar();
        candidato.trabajar();


        System.out.println("Salario mensual de " + candidato.getNombre() + ": $" + candidato.calcularSalario());


    }
}