package examen.servidor.Prueba2.DAO.proyectos;

import examen.servidor.Prueba2.entities.Proyecto;

import java.util.List;

public interface DAOProyectos {
    public List<Proyecto> lista();
    public Proyecto getProyectoId(int id);
    public List<Proyecto> addProyecto(Proyecto proyecto);
    public void removeProyecto(int id);
}
