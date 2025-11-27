package examen.servidor.Prueba2.DAO.tareas;

import examen.servidor.Prueba2.DAO.DAOFactory;
import examen.servidor.Prueba2.context.DBConnection;
import examen.servidor.Prueba2.entities.Especialidad;
import examen.servidor.Prueba2.entities.Especialista;
import examen.servidor.Prueba2.entities.Proyecto;
import examen.servidor.Prueba2.entities.Tarea;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOTareasSQL implements DAOTareas{

    @Override
    public List<Tarea> addTarea(Tarea tarea) {
        List<Tarea> listaTareas = new ArrayList<>();
        String query = "INSERT INTO tareas (codigo, nombre, proyecto, especialidad, especialista) VALUES (?, ?, ?, ?, ?)";

        int idProyecto=1;
        if(tarea.proyecto != null && tarea.proyecto.id != 0){
            idProyecto=tarea.proyecto.id;
        }

        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(query);
            statement.setObject(1, tarea.codigo);
            statement.setObject(2, tarea.nombre);
            statement.setObject(3, idProyecto);
            statement.setObject(4, tarea.especialidad.codigo);
            statement.setObject(5, tarea.especialista.id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listaTareas;
    }

    @Override
    public List<Tarea> getTareasIdProyecto(int idProyecto) {
        List<Tarea> listaTareas = new ArrayList<>();
        String query = "select * from tareas where proyecto = ?";

        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(query);
            statement.setObject(1, idProyecto);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                Tarea tarea = new Tarea();
                tarea.codigo(rs.getString("codigo"))
                        .nombre(rs.getString("nombre"))
                        .proyecto(new Proyecto().id(rs.getInt("proyecto")))
                        .especialidad(DAOFactory.getInstance().getEspecialidades().getEspecialidadCodigo(rs.getString("especialidad")))
                        .especialista(DAOFactory.getInstance().getDaoEspecialistas().getListaEspecialidadCodigo(rs.getInt("especialista")));
                listaTareas.add(tarea);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listaTareas;
    }
}
