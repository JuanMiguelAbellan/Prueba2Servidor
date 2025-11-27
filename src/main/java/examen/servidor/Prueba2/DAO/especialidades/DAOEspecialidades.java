package examen.servidor.Prueba2.DAO.especialidades;

import examen.servidor.Prueba2.entities.Especialidad;
import examen.servidor.Prueba2.entities.Especialista;

import java.util.List;

public interface DAOEspecialidades {
    public List<Especialidad> lista();
    public Especialidad getEspecialidadCodigo(String codigo);
}
