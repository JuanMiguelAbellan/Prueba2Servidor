package examen.servidor.Prueba2.entities;

import java.util.ArrayList;
import java.util.List;

public class Proyecto {
    public int id;
    public String nombre;
    public List<Tarea> tareas = new ArrayList<>();

    public Proyecto() {
    }

    public Proyecto tareas(List<Tarea> listaTareas){
        this.tareas=listaTareas;
        return this;
    }


    public String getNombre() {
        return nombre;
    }

    public int getId() {
        return id;
    }

    public Proyecto id(int id) {
        this.id = id;
        return this;
    }

    public Proyecto nombre(String nombre) {
        this.nombre = nombre;
        return this;
    }
}
