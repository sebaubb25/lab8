import java.time.LocalTime;

public class RegistroAsistencia {

    private Empleado empleado;
    private LocalTime hora;

    public RegistroAsistencia(Empleado empleado, LocalTime hora) {
        this.empleado = empleado;
        this.hora = hora;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public LocalTime getHora() {
        return hora;
    }
}