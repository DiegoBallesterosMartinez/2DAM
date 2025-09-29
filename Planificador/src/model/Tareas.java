package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Tareas implements Planificador {

    private int id;
    private String titulo;
    private String descripcion;
    private LocalDate fecha;
    private boolean completada = false;
    private Prioridad prioridad = Prioridad.BAJA;

    private List<String> personas = new ArrayList<>();
    private List<String> encargos = new ArrayList<>();

    public enum Prioridad { BAJA, MEDIA, ALTA }

    public Tareas() {}

    public Tareas(int id, String titulo, String descripcion, LocalDate fecha, Prioridad prioridad) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.prioridad = prioridad;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("ID: " + id);
        System.out.println("Título: " + titulo);
        System.out.println("Descripción: " + descripcion);
        System.out.println("Fecha: " + fecha);
        System.out.println("Completada: " + completada);
        System.out.println("Prioridad: " + prioridad);
        System.out.println("Personas: " + personas);
        System.out.println("Encargos: " + encargos);
    }

    // Getters y Setters
    @Override
    public int getId() { return id; }

    public void setId(int id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }
    public Prioridad getPrioridad() { return prioridad; }
    public void setPrioridad(Prioridad prioridad) { this.prioridad = prioridad; }

    public void addPersona(String persona) { personas.add(persona); }
    public void addEncargo(String encargo) { encargos.add(encargo); }
}
