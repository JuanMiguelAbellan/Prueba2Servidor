package examen.servidor.Prueba2.rest;

import examen.servidor.Prueba2.DAO.DAOFactory;
import examen.servidor.Prueba2.entities.Especialidad;
import examen.servidor.Prueba2.entities.Proyecto;
import examen.servidor.Prueba2.entities.Tarea;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RestApi {

    @GetMapping("/api/proyectos")
    public List<Proyecto> lista(){
        return DAOFactory.getInstance().getDaoProyectos().lista();
    }

    @GetMapping("/api/proyectos/{id}")
    public Proyecto proyectoTareas(@PathVariable int id){
        Proyecto proyecto= DAOFactory.getInstance().getDaoProyectos().getProyectoId(id);
        return proyecto;
    }

    @PostMapping("/api/proyectos/{id}")
    public Proyecto addTarea(@PathVariable int id,
                             @RequestBody Tarea nuevaTarea){
        DAOFactory.getInstance().getDaoTareas().addTarea(nuevaTarea);
        return proyectoTareas(id);
    }

    @DeleteMapping("/api/proyectos/{id}")
    public List<Proyecto> removeProyecto(@PathVariable int id){
        DAOFactory.getInstance().getDaoProyectos().removeProyecto(id);
        return lista();
    }

    @GetMapping("/api/especialidades")
    public List<Especialidad> listaEspecialidades(){
        return DAOFactory.getInstance().getEspecialidades().lista();
    }
}
