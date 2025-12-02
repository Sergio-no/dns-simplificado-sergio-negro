import java.io.*;
import java.net.*;

public class ClienteDNS {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000)) {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            System.out.println("Conectado al servidor DNS.");
            System.out.println("Ejemplos: LOOKUP A google.com o EXIT");

            String linea;
            while (true) {
                System.out.print("> ");
                linea = br.readLine();
                salida.println(linea);
                String respuesta = entrada.readLine();
                System.out.println("Servidor: " + respuesta);

                if (linea.equalsIgnoreCase("exit")) { break; }
            }

        } catch (IOException e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}
