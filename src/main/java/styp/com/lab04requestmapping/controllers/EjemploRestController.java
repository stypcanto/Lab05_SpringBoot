package styp.com.lab04requestmapping.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import styp.com.lab04requestmapping.DTO.ClaseDTO;
import styp.com.lab04requestmapping.models.Empleados;

import java.util.HashMap;
import java.util.Map;

@RestController // Sus metodos van manejar metodos  de Rest, en este caso te muestra JSON
@RequestMapping("/api")
public class EjemploRestController {



    @RequestMapping(path="/detalles_info2")


    public  ClaseDTO detalles_info2(){
        ClaseDTO usuario1 = new ClaseDTO();
        usuario1.setTitulo("Administrador");
        usuario1.setUsuario("InformatigCnfig");


        return usuario1;
    }


}
