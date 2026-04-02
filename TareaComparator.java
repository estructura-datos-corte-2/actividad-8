import java.util.Comparator;

public class TareaComparator implements Comparator<Tarea> {
    @Override
    public int compare(Tarea t1, Tarea t2) {
        int prioridad = t1.prioridad.compareTo(t2.prioridad);
        if (prioridad != 0) return prioridad;
        return t1.fecha.compareTo(t2.fecha);
    }
}
