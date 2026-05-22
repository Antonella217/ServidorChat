import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

// Hilo que permite al operador del servidor escribir mensajes al cliente
public class EmisorServidor implements Runnable {

    private final PrintWriter salida;
    private final int idCliente;
    private volatile boolean activo = true;

    public EmisorServidor(PrintWriter salida, int idCliente) {
        this.salida = salida;
        this.idCliente = idCliente;
    }

    @Override
    public void run() {
        System.out.println("[Servidor] Escribe mensajes para Cliente-" + idCliente + " (o 'salir'):");
        try (BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in))) {
            String mensaje;
            while (activo && (mensaje = teclado.readLine()) != null) {
                salida.println("[Servidor]: " + mensaje);
                if (mensaje.equalsIgnoreCase("salir")) {
                    activo = false;
                    break;
                }
            }
        } catch (IOException e) {
            if (activo) {
                System.err.println("[EmisorServidor] Error: " + e.getMessage());
            }
        }
        System.out.println("[EmisorServidor] Hilo emisor finalizado.");
    }

    public void detener() {
        activo = false;
    }
}
