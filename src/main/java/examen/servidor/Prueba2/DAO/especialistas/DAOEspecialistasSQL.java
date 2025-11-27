package examen.servidor.Prueba2.DAO.especialistas;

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

public class DAOEspecialistasSQL implements  DAOEspecialistas{

    @Override
    public Especialista getListaEspecialidadCodigo(int id) {
        Especialista especialista = new Especialista();
        String query = "select * from especialistas where id = ?";

        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(query);
            statement.setObject(1, id);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                especialista.id(rs.getInt("id"))
                        .nombre(rs.getString("nombre"))
                        .especialidad(DAOFactory.getInstance().getEspecialidades().getEspecialidadCodigo(rs.getString("especialidad")));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return especialista;
    }

    public List<Especialista> getListaEspecialidad(String especialidad){
        List<Especialista> listaEspecialistas = new ArrayList<>();
        String query = "select * from especialistas where especialidad like ?";

        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(query);
            statement.setObject(1, "%"+especialidad+"%");
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                Especialista especialista = new Especialista();
                especialista.id(rs.getInt("id"))
                        .nombre(rs.getString("nombre"))
                        .especialidad(new Especialidad().codigo(especialidad));
                listaEspecialistas.add(especialista);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listaEspecialistas;
    }

}
