import java.util.*;

public class GestorTareas {
    private LinkedList<Tarea> lista = new LinkedList<>();

    public void agregar(Tarea t) {
        lista.add(t);
    }

    public void eliminarCompletadas() {
        lista.removeIf(t -> t.completada);
    }

    public void ordenar() {
        Collections.sort(lista, new TareaComparator());
    }

    public void mostrar() {
        lista.forEach(System.out::println);
    }
}