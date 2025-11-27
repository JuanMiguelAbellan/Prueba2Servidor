package examen.servidor.Prueba2.entities;

public class Tarea {
    public String codigo;
    public String nombre;
    public Proyecto proyecto;
    public Especialidad especialidad;
    public Especialista especialista;

    public Tarea() {
    }
    public Tarea codigo(String codigo) {
        this.codigo = codigo;
        return this;
    }
    public String getNombre() {
        return nombre;
    }

    public Tarea nombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public Tarea proyecto(Proyecto proyecto) {
        this.proyecto = proyecto;
        return this;
    }


    public Tarea especialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
        return this;
    }


    public Tarea especialista(Especialista especialista) {
        this.especialista = especialista;
        return this;
    }
}
