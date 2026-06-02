import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalTime;

public class GestorArchivos {

    public void registrarIngreso(RegistroAsistencia registro, String nombreArchivo) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo, true))) {

            String linea= "Rut: " + registro.getEmpleado().getRut() + " | Nombre: " + registro.getEmpleado().getNombre() + " | Hora de ingreso: " + registro.getHora();

            if (registro.getHora().isAfter(LocalTime.of(5, 0))) {
                linea += " [ATRASO]";
            }

            bw.write(linea);
            bw.newLine();

        } catch (IOException e) {
            System.out.println("Error al registrar ingreso.");
        }
    }

    public void registrarSalida(RegistroAsistencia registro, String nombreArchivo) {

        try (BufferedWriter bw=new BufferedWriter(new FileWriter(nombreArchivo, true))) {

            String linea ="Rut: " + registro.getEmpleado().getRut() + " | Nombre: " + registro.getEmpleado().getNombre() + " | Hora de salida: " + registro.getHora();

            LocalTime horaLimite = LocalTime.of(16, 0);

            if (registro.getHora().isAfter(horaLimite)) {
                Duration tiempoExtra = Duration.between(horaLimite, registro.getHora());

                long horas = tiempoExtra.toHours();
                long minutos = tiempoExtra.toMinutes() % 60;

                linea += " [TIEMPO EXTRA: " + horas + "h " + minutos + "m]";
            }

            bw.write(linea);
            bw.newLine();

        } catch (IOException e) {
            System.out.println("Error al registrar salida.");
        }
    }
}