package examen.servidor.Prueba2.entities;

public class Especialista {
    public int id;
    public String nombre;
    public Especialidad especialidad;

    public Especialista() {
    }

    public Especialista id(int id) {
        this.id = id;
        return this;
    }

    public String getNombre() {
        return nombre;
    }

    public Especialista nombre(String nombre) {
        this.nombre = nombre;
        return this;
    }


    public Especialista especialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
        return this;
    }
}
