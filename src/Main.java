import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Main {

    public static void main(String[] args) {

        Empleado empleado=new Empleado("22313528-5", "enrique albornoz");

        RegistroAsistencia ingreso =new RegistroAsistencia(empleado,LocalTime.of(5, 0));

        RegistroAsistencia salida=new RegistroAsistencia(empleado,LocalTime.of(15, 0));

        DateTimeFormatter formato=DateTimeFormatter.ofPattern("dd_MM_yyyy");

        String fecha=LocalDate.now().format(formato);

        String archivoIngreso="Ingreso Empleados Fecha:" + fecha + ".txt";

        String archivoSalida="Salida Empleados Fecha:" + fecha + ".txt";

        GestorArchivos gestor = new GestorArchivos();

        gestor.registrarIngreso(ingreso, archivoIngreso);
        gestor.registrarSalida(salida, archivoSalida);

        System.out.println(empleado);
        System.out.println(archivoIngreso);
        System.out.println(archivoSalida);
        System.out.println("Registros guardados correctamente.");
    }
}