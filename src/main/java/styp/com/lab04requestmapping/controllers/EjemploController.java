package styp.com.lab04requestmapping.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import styp.com.lab04requestmapping.models.Empleados;

import java.util.Map;

@Controller // Manejará acceso tipo HTTP
public class EjemploController {

    @GetMapping("/detalles_info")
    public String info(Model model){

        Empleados empleado1 = new Empleados("Juan", "Rodriguez", null, "Gerente",
                35, 95959595, 001);

       model.addAttribute("Empleado", empleado1);

        // Spring buscará un archivo detalles_info.html en /templates
        return "detalles_info";
    }
}
