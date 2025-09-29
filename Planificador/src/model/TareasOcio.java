package model;

import java.time.LocalDate;

public class TareasOcio extends Tareas {

    private String ubicacion;

    public TareasOcio(int id, String titulo, String descripcion, LocalDate fecha,
                      Prioridad prioridad, String ubicacion) {
        super(id, titulo, descripcion, fecha, prioridad);
        this.ubicacion = ubicacion;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Ubicación: " + ubicacion);
    }
}
