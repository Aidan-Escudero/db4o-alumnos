
import com.db4o.Db4oEmbedded;
import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.db4o.query.Predicate;
import java.util.ArrayList;

/**
 *
 * @author aidan
 */
public class GestorAlumnos {

    private final String RUTA = "alumnos.db4o";

    public void altaAlumno(Alumno al) throws MyException {
        ObjectContainer db = Db4oEmbedded.openFile(RUTA); // Se abre la conexión

        try {
            db.store(al); // Guarda el objeto directamente
        } catch (Exception e) {
            throw new MyException("Error al insertar alumno: " + e.getMessage());
        } finally {
            if (db != null) {
                db.close(); // Si ha dado error o lo ha guardado, se cierra...
            }
        }
    }

    public Alumno buscarPorExpediente(final int exp) throws MyException {
        ObjectContainer db = Db4oEmbedded.openFile(RUTA);
        try {
            ObjectSet<Alumno> res = db.query(new Predicate<Alumno>() {
                @Override
                public boolean match(Alumno a) {
                    return a.getExpediente() == exp;
                }
            });

            if (res.hasNext()) {
                return res.next();
            } else {
                throw new MyException("No existe el alumno con expediente: " + exp);
            }
        } finally {
            db.close();
        }
    }

    public ArrayList<Alumno> listadoAlumnos() throws MyException {
        ObjectContainer db = Db4oEmbedded.openFile(RUTA);

        try {
            ObjectSet<Alumno> res = db.query(Alumno.class); // Coge todos los objetos Alumno
            return new ArrayList<Alumno>(res);
        } catch (Exception e) {
            throw new MyException("Error al listar: " + e.getMessage());
        } finally {
            db.close();
        }
    }
}
