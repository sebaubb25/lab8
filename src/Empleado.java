public class Empleado {

    private String rut;
    private String nombre;

    public Empleado(String rut, String nombre) {
        this.rut = rut;
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }
}