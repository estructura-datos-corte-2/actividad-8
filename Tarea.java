import java.time.LocalDate;

public class Tarea {
    String descripcion;
    LocalDate fecha;
    Prioridad prioridad;
    boolean completada;

    public Tarea(String descripcion, LocalDate fecha, Prioridad prioridad) {
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.prioridad = prioridad;
        this.completada = false;
    }

    @Override
    public String toString() {
        return descripcion + " | " + prioridad + " | " + fecha + " | " + (completada ? "✔" : "✘");
    }
}