import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ManejadorCliente implements Runnable {

    private final Socket socketCliente;
    private final int idCliente;

    public ManejadorCliente(Socket socketCliente, int idCliente) {
        this.socketCliente = socketCliente;
        this.idCliente = idCliente;
    }

    @Override
    public void run() {
        System.out.println("[Hilo-" + idCliente + "] Conexion aceptada desde: "
                + socketCliente.getInetAddress().getHostAddress());

        try (
            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socketCliente.getInputStream()));
            PrintWriter salida = new PrintWriter(socketCliente.getOutputStream(), true)
        ) {
            salida.println("Bienvenido al ServidorChat. Escribe 'salir' para desconectarte.");

            // Hilo que permite al servidor escribir mensajes al cliente (Parte 3)
            EmisorServidor emisor = new EmisorServidor(salida, idCliente);
            Thread hiloEmisor = new Thread(emisor);
            hiloEmisor.setDaemon(true);
            hiloEmisor.start();

            // Recibir mensajes del cliente e imprimirlos en consola del servidor
            String mensajeRecibido;
            while ((mensajeRecibido = entrada.readLine()) != null) {
                System.out.println("[Cliente-" + idCliente + "]: " + mensajeRecibido);

                if (mensajeRecibido.equalsIgnoreCase("salir")) {
                    emisor.detener();
                    salida.println("Hasta luego. Conexion cerrada.");
                    System.out.println("[Hilo-" + idCliente + "] Cliente solicito desconexion.");
                    break;
                }
            }

        } catch (IOException e) {
            System.err.println("[Hilo-" + idCliente + "] Error: " + e.getMessage());
        } finally {
            try {
                socketCliente.close();
            } catch (IOException e) {
                System.err.println("[Hilo-" + idCliente + "] Error al cerrar socket: " + e.getMessage());
            }
            System.out.println("[Hilo-" + idCliente + "] Hilo finalizado.");
        }
    }
}
