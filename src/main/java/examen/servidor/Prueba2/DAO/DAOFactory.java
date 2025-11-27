package examen.servidor.Prueba2.DAO;

import examen.servidor.Prueba2.DAO.especialidades.DAOEspecialidades;
import examen.servidor.Prueba2.DAO.especialidades.DAOEspecialidadesSQL;
import examen.servidor.Prueba2.DAO.especialistas.DAOEspecialistas;
import examen.servidor.Prueba2.DAO.especialistas.DAOEspecialistasSQL;
import examen.servidor.Prueba2.DAO.proyectos.DAOProyectos;
import examen.servidor.Prueba2.DAO.proyectos.DAOProyectosSQL;
import examen.servidor.Prueba2.DAO.tareas.DAOTareas;
import examen.servidor.Prueba2.DAO.tareas.DAOTareasSQL;

public class DAOFactory {
    private static final DAOFactory daoFactory = new DAOFactory();
    private DAOEspecialidades daoEspecialidades;
    private DAOEspecialistas daoEspecialistas;
    private DAOProyectos daoProyectos;
    private DAOTareas daoTareas;

    private DAOFactory(){}

    public static DAOFactory getInstance() {
        return daoFactory;
    }

    public DAOEspecialidades getEspecialidades(){
        if(daoEspecialidades == null){
            daoEspecialidades = new DAOEspecialidadesSQL();
        }
        return daoEspecialidades;
    }
    public DAOEspecialistas getDaoEspecialistas(){
        if(daoEspecialistas == null){
            daoEspecialistas = new DAOEspecialistasSQL() {
            };
        }
        return daoEspecialistas;
    }
    public DAOProyectos getDaoProyectos(){
        if(daoProyectos == null){
            daoProyectos = new DAOProyectosSQL();
        }
        return daoProyectos;
    }
    public DAOTareas getDaoTareas(){
        if(daoTareas == null){
            daoTareas = new DAOTareasSQL();

        }
        return daoTareas;
    }
}
