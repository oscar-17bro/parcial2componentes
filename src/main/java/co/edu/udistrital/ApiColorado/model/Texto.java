package co.edu.udistrital.ApiColorado.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Texto {
    private String id;
    private String titulo;
    private String cuerpo; // Contenido del texto
}