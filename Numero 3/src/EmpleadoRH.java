public class EmpleadoRH extends Empleado {

    public EmpleadoRH(String nombre, String apellidos, String puesto) {
            super(nombre, apellidos, puesto);
    }

    public void contratarEmpleado(Empleado nuevoEmpleado) {
        System.out.println(this.getNombre() + " de RH ha contratado formalmente a: "
                + nuevoEmpleado.getNombre() + " " + nuevoEmpleado.getApellidos()
                + " para el puesto de " + nuevoEmpleado.getPuesto() + ".");
    }
}
