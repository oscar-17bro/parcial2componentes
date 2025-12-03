package co.edu.udistrital.ApiColorado.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AutorController {

    @GetMapping("/autor")
    public String autor() {
        return "Oscar Daniel Colorado Yara";
    }
}
