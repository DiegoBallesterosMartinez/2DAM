package model;

import java.time.LocalDate;

public class TareasTrabajo extends Tareas {

    private String empresa;

    public TareasTrabajo(int id, String titulo, String descripcion, LocalDate fecha,
                         Prioridad prioridad, String empresa) {
        super(id, titulo, descripcion, fecha, prioridad);
        this.empresa = empresa;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Empresa: " + empresa);
    }
}
