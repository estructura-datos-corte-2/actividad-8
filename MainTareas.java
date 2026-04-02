import java.time.LocalDate;

public class MainTareas {
    public static void main(String[] args) {
        GestorTareas g = new GestorTareas();

        g.agregar(new Tarea("Estudiar", LocalDate.now(), Prioridad.ALTA));
        g.agregar(new Tarea("Dormir", LocalDate.now().plusDays(1), Prioridad.BAJA));

        g.ordenar();
        g.mostrar();
    }
}