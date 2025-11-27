package examen.servidor.Prueba2.DAO.proyectos;

import examen.servidor.Prueba2.DAO.DAOFactory;
import examen.servidor.Prueba2.context.DBConnection;
import examen.servidor.Prueba2.entities.Proyecto;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOProyectosSQL implements DAOProyectos{

    @Override
    public List<Proyecto> lista() {
        List<Proyecto> listaProyectos= new ArrayList<>();
        String query = "select * from proyectos";

        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(query);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                Proyecto proyecto = new Proyecto();
                proyecto.nombre(rs.getString("nombre"))
                        .id(rs.getInt("id"));
                listaProyectos.add(proyecto);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listaProyectos;
    }

    @Override
    public Proyecto getProyectoId(int id) {
        Proyecto proyecto = new Proyecto();
        String query = "select * from proyectos where id = ?";

        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(query);
            statement.setObject(1, id);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                proyecto.nombre(rs.getString("nombre"))
                        .id(rs.getInt("id"))
                        .tareas(DAOFactory.getInstance().getDaoTareas().getTareasIdProyecto(id));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return proyecto;
    }

    @Override
    public List<Proyecto> addProyecto(Proyecto proyecto) {
        String query = "INSERT INTO proyectos (nombre) VALUES(?)";

        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(query);
            statement.setObject(1, proyecto.getNombre());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista();
    }

    @Override
    public void removeProyecto(int id) {
        String query = "delete from proyectos where id = ?";

        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(query);
            statement.setObject(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
