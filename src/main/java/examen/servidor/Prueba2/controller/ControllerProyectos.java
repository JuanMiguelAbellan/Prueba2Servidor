package examen.servidor.Prueba2.controller;

import examen.servidor.Prueba2.DAO.DAOFactory;
import examen.servidor.Prueba2.entities.Proyecto;
import examen.servidor.Prueba2.entities.Tarea;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ControllerProyectos {

    @GetMapping("/proyectos")
    public String index(Model model){
        model.addAttribute("proyectos", DAOFactory.getInstance().getDaoProyectos().lista());

        return "proyectos";
    }

    @GetMapping("/proyectos/{id}")
    public String proyectoDetalle(Model model,
                                  @PathVariable int id){
        List<Tarea> listaTareas = DAOFactory.getInstance().getDaoTareas().getTareasIdProyecto(id);
        Proyecto proyecto = DAOFactory.getInstance().getDaoProyectos().getProyectoId(id);

        model.addAttribute("id", id);
        model.addAttribute("nombre", proyecto.getNombre());
        model.addAttribute("tareas", listaTareas);
        return "proyectoDetalle";
    }

    @PostMapping("/proyecto/borrar/{id}")
    public String borrarProyecto(@PathVariable int id){
        DAOFactory.getInstance().getDaoProyectos().removeProyecto(id);
        return "redirect:/proyectos";
    }

    @GetMapping("/proyectos/nuevo")
    public String formularioNuevo(){
        return "nuevoProyecto";
    }

    @PostMapping("/proyectos/save")
    public String saveProyecto(@RequestParam(name = "nombre") String nombre){
        Proyecto nuevoProyecto = new Proyecto().nombre(nombre);
        DAOFactory.getInstance().getDaoProyectos().addProyecto(nuevoProyecto);
        return "redirect:/proyectos";
    }
}
