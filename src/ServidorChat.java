import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorChat {

    private static final int PUERTO = 5000;

    public static void main(String[] args) {
        System.out.println("ServidorChat iniciado. Escuchando en el puerto " + PUERTO + "...");

        int contadorClientes = 0;

        // Punto 2: establecer un ServerSocket que escucha en un puerto especifico
        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {

            // Bucle principal: el servidor acepta conexiones indefinidamente
            while (true) {
                // Bloquea hasta que un cliente solicite conexion
                Socket socketCliente = serverSocket.accept();
                contadorClientes++;

                // Punto 3: lanzar un nuevo hilo para atender al cliente
                ManejadorCliente manejador = new ManejadorCliente(socketCliente, contadorClientes);
                Thread hilo = new Thread(manejador);
                hilo.start();

                System.out.println("[Servidor] Hilo-" + contadorClientes
                        + " lanzado. Clientes activos: " + Thread.activeCount());
            }

        } catch (IOException e) {
            System.err.println("[Servidor] Error fatal: " + e.getMessage());
        }
    }
}
