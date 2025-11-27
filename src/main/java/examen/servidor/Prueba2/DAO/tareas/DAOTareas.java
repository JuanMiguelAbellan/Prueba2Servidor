package examen.servidor.Prueba2.DAO.tareas;

import examen.servidor.Prueba2.entities.Tarea;

import java.util.List;

public interface DAOTareas {
    List<Tarea> addTarea(Tarea tarea);
    List<Tarea> getTareasIdProyecto(int idProyecto);
}
