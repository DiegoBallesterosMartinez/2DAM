package model;

import java.util.ArrayList;
import java.util.List;

public class Lista implements Planificador {

    private int id;
    private List<String> elementos = new ArrayList<>();

    public Lista(int id) {
        this.id = id;
    }

    public void addElemento(String elem) {
        elementos.add(elem);
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Lista ID: " + id);
        System.out.println("Elementos: " + elementos);
    }
}
