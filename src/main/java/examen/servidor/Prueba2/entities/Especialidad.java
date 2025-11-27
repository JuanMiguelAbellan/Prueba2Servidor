package examen.servidor.Prueba2.entities;

import java.util.ArrayList;
import java.util.List;

public class Especialidad {
    public String codigo;
    public String nombre;
    public List<Especialista> especialistas = new ArrayList<>();

    public Especialidad() {
    }

    public Especialidad especialistas(List<Especialista> especialistas) {
        this.especialistas = especialistas;
        return this;
    }

    public Especialidad codigo(String codigo) {
        this.codigo = codigo;
        return this;
    }

    public String getNombre() {
        return nombre;
    }

    public Especialidad setNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public Especialidad nombre(String nombre) {
        this.nombre = nombre;
        return this;
    }
}
