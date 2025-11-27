package examen.servidor.Prueba2.DAO.especialistas;

import examen.servidor.Prueba2.entities.Especialidad;
import examen.servidor.Prueba2.entities.Especialista;

import java.util.List;

public interface DAOEspecialistas {
    public Especialista getListaEspecialidadCodigo(int id);
    public List<Especialista> getListaEspecialidad(String especialidad);
}
