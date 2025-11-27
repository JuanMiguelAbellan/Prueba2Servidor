package examen.servidor.Prueba2.DAO.especialidades;

import examen.servidor.Prueba2.DAO.DAOFactory;
import examen.servidor.Prueba2.context.DBConnection;
import examen.servidor.Prueba2.entities.Especialidad;
import examen.servidor.Prueba2.entities.Especialista;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOEspecialidadesSQL implements DAOEspecialidades{
    @Override
    public List<Especialidad> lista() {
        List<Especialidad> listaEspecialidades = new ArrayList<>();
        String query = "select * from especialidades";

        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(query);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                Especialidad especialidad = new Especialidad();
                especialidad.codigo(rs.getString("codigo"));
                especialidad.setNombre(rs.getString("nombre"));
                especialidad.especialistas(DAOFactory.getInstance().getDaoEspecialistas().getListaEspecialidad(rs.getString("codigo")));
                listaEspecialidades.add(especialidad);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listaEspecialidades;
    }

    @Override
    public Especialidad getEspecialidadCodigo(String codigo) {
        Especialidad especialidad= new Especialidad();
        String query = "select * from especialidades where codigo like ?";

        try{
            PreparedStatement statement = DBConnection.getInstance().prepareStatement(query);
            statement.setObject(1, "%"+codigo+"%");
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                especialidad.codigo(rs.getString("codigo"));
                especialidad.setNombre(rs.getString("nombre"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return especialidad;
    }

}
