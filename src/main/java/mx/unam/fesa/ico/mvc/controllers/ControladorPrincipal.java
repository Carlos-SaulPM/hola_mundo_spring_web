package mx.unam.fesa.ico.mvc.controllers;

import mx.unam.fesa.ico.mvc.models.ComidaMascota;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/tienda")
public class ControladorPrincipal {

    @GetMapping("/adultos")
    public String mostrarAdultos(){
        return "pagina_uno";
    }
    @GetMapping("/mascotas")
    public String mostrarMascotas(Model model){
        ComidaMascota comidaMascota = new ComidaMascota("Croquetas de pedigree",
                35.50F,
                "https://www.pedigree.com.mx/cdn-cgi/image/format=auto,q=90/sites/g/files/fnmzdf1501/files/2024-11/ADULTO-2KG.png");
        model.addAttribute("food", comidaMascota);
        return "mascotas";

    }

    @GetMapping("/inicio")
    public String mostrarInicio(){
        return "inicio";
    }

}
