
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author aidan
 */
public class Main {

    public static void main(String[] args) {

        Scanner myScanner = new Scanner(System.in);
        GestorAlumnos gestor = new GestorAlumnos();
        try {
            gestor.altaAlumno(new Alumno(1, "Aidan", "Escudero"));
            gestor.altaAlumno(new Alumno(2, "Leonardo", "Batiste"));
            gestor.altaAlumno(new Alumno(3, "Mario", "García"));

            System.out.println("LISTADO DE ALUMNOS");
            ArrayList<Alumno> lista = gestor.listadoAlumnos();
            for (Alumno a : lista) {
                System.out.println(a);
            }

            System.out.print("Introduce exp a buscar: ");
            int exp = myScanner.nextInt();
            System.out.println("Resultado: " + gestor.buscarPorExpediente(exp));

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
