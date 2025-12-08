    import java.io.*;
    import java.net.*;
    import java.util.ArrayList;
    import java.util.HashMap;
    import java.util.List;

    public class ServidorDNS {

        private static HashMap<String, List<Registro>> registros = new HashMap<>();

        public static void main(String[] args) {

            cargarFichero("fichero.txt");

            int puerto = 5000;

            try (ServerSocket server = new ServerSocket(puerto)) {
                System.out.println("Servidor DNS Fase 1 escuchando en " + puerto);

                Socket cliente = server.accept();
                System.out.println("Cliente conectado.");

                BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);

                String linea;
                while ((linea = entrada.readLine()) != null) {
                    if (linea.equalsIgnoreCase("exit")) {
                        salida.println("200 Adios mirrey");
                        break;
                    }

                    if (linea.equalsIgnoreCase("LIST")) {
                        salida.println("150 Inicio listado");
                        try (BufferedReader br = new BufferedReader(new FileReader("fichero.txt"))) {
                            String l;
                            while ((l = br.readLine()) != null) {
                                salida.println(l);
                            }
                        } catch (IOException e) {
                            salida.println("500 Error leyendo fichero");
                        }
                        salida.println("226 Fin listado");
                        continue;
                    }

                    String[] partes = linea.split(" ");
                    String comando = partes[0];

                    if (comando.equalsIgnoreCase("REGISTER")) {
                        if (partes.length != 4) {
                            salida.println("400 Bad Request");
                            continue;
                        }

                        String dominioNuevo = partes[1];
                        String tipoNuevo = partes[2];
                        String valorNuevo = partes[3];

                        try {
                            if (!registros.containsKey(dominioNuevo)) {
                                registros.put(dominioNuevo, new ArrayList<>());
                            }

                            registros.get(dominioNuevo).add(new Registro(tipoNuevo, valorNuevo));

                            try (FileWriter fw = new FileWriter("fichero.txt", true)) {
                                fw.write(dominioNuevo + " " + tipoNuevo + " " + valorNuevo + "\n");
                            }

                            salida.println("200 Record added");

                        } catch (Exception e) {
                            salida.println("500 Server error");
                        }
                        continue;
                    }

                    if (partes.length != 3) {
                        salida.println("400 Bad Request");
                        continue;
                    }

                    String tipo = partes[1];
                    String dominio = partes[2];

                    if (!comando.equalsIgnoreCase("LOOKUP")) {
                        salida.println("400 Bad Request");
                        continue;
                    }

                    List<Registro> lista = registros.get(dominio);

                    if (lista == null) {
                        salida.println("404 Not Found");
                        continue;
                    }

                    boolean encontrado = false;

                    for (Registro r : lista) {
                        if (r.getTipo().equalsIgnoreCase(tipo)) {
                            salida.println("200 " + r.getValor());
                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        salida.println("404 Not Found");
                    }




    //                if (!tipo.equalsIgnoreCase("A")) {
    //                    salida.println("400 Bad Request");
    //                    continue;
    //                }
    //
    //                if (registros.containsKey(dominio)) {
    //                    String ip = registros.get(dominio);
    //                    salida.println("200 " + ip);
    //                } else {
    //                    salida.println("404 Not Found");
    //                }
                }
                cliente.close();
                System.out.println("Conexión cerrada.");

            } catch (IOException e) {
                System.out.println("Error servidor: " + e.getMessage());
            }
        }

        private static void cargarFichero(String ruta) {
            try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] partes = linea.split(" ");

                    if (partes.length == 3) {
                        String dominio = partes[0];
                        String tipo = partes[1];
                        String ip = partes[2];

                        if (!registros.containsKey(dominio)) {
                            registros.put(dominio, new ArrayList<>());
                        }
                        registros.get(dominio).add(new Registro(tipo, ip));
                    }
                }

                System.out.println("Registros cargados correctamente.");

            } catch (Exception e) {
                System.out.println("Error cargando fichero: " + e.getMessage());
            }
        }
    }
