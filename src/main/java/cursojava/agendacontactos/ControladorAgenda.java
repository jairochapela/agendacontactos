package cursojava.agendacontactos;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ControladorAgenda {
    
    @GetMapping("/")
    public String mostrarInicio() {
        return "redirect:/contactos";
    }

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @GetMapping("/contactos")
    public String mostrarContactos(
        @RequestParam(required = false) String q,
        @RequestParam(defaultValue = "1") int pagina,
        Model modelUI
    ) {
        ContactoDAO contactoDAO = new ContactoDAO();
        int itemsPorPagina = 20;
        if (pagina < 1) {
            pagina = 1;
        }
        int desde = (pagina - 1) * itemsPorPagina;
        List<Contacto> contactos = contactoDAO.obtenerContactos(q, desde, itemsPorPagina);
        modelUI.addAttribute("contactos", contactos);
        modelUI.addAttribute("pagina", pagina);
        modelUI.addAttribute("desde", desde + 1);
        modelUI.addAttribute("q", q);
        return "contactos";
    }

    @GetMapping("/contactos/{id}")
    public String mostrarDetalleContacto(@PathVariable("id") int id, Model modelUI) {
        ContactoDAO contactoDAO = new ContactoDAO();
        Contacto contacto = contactoDAO.obtenerDetalleContacto(id);
        if (contacto != null) {
            modelUI.addAttribute("contacto", contacto);
            return "contacto-detalle";
        } else {
            return "not-found";
        }
    }

    @GetMapping("/contactos/{id}/edit")
    public String mostrarEditorContacto(@PathVariable("id") int id, Model modelUI) {
        ContactoDAO contactoDAO = new ContactoDAO();
        Contacto contacto = contactoDAO.obtenerDetalleContacto(id);
        if (contacto != null) {
            modelUI.addAttribute("contacto", contacto);
            return "contacto-edit";
        } else {
            return "not-found";
        }
    }    

    @PostMapping("/contactos/{id}/edit")
    public String modificarContacto(Contacto contacto) {
        ContactoDAO contactoDAO = new ContactoDAO();
        contactoDAO.actualizarContacto(contacto);
        return "redirect:/contactos/" + contacto.getId();
    }

    @PostMapping("/contactos/{id}/delete")
    public String eliminarContacto(Contacto contacto) {
        ContactoDAO contactoDAO = new ContactoDAO();
        contactoDAO.eliminarContacto(contacto.getId());
        return "redirect:/contactos";
    }

    @GetMapping("/contactos/new")
    public String mostrarFormCrearContacto(Model modelUI) {
        java.util.Random random = new java.util.Random();
        int id = random.nextInt(100000); // Generar un ID aleatorio para el nuevo contacto
        Contacto contacto = new Contacto(id, "", "", "", "");
        modelUI.addAttribute("contacto", contacto);
        return "contacto-new";
    }

    @PostMapping("/contactos/new")
    public String crearContacto(Contacto contacto) {
        ContactoDAO contactoDAO = new ContactoDAO();
        contactoDAO.crearContacto(contacto);
        return "redirect:/contactos";
    }
}
