import java.util.ArrayList;
import java.util.HashMap;

public class EjemploRegistros {
    HashMap<String, ArrayList<String>> registros;

    public EjemploRegistros() {
        registros = new HashMap<>();

        // coger archivo, leer, por cada linea cortar por espacio, Dominio Tipo Valor
        /*Registro r1 = new Registro("google","A","127.23.1");
        Registro r2 = new Registro("educa.madrid.org","A","127.23.1");
        Registro r3 = new Registro("google","A","127.23.1");
        Registro r4 = new Registro("google","A","127.23.1");

        registros.put("google.com", new ArrayList<Registro>());

        registros.get("google.com").add(r1);
        registros.get("google.com").add(r2);

        registros.put("educa.madrid.org", new ArrayList<Registro>());
        registros.get("educa.madrid.org").add(r2);*/
    }
}
