package co.edu.udistrital.ApiColorado.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConteoResultado {
    // Requisito 3
    private Map<String, Long> conteoPorTermino; 
    // Requisito 4
    private Map<String, Double> porcentajeSobreTotalEncontrado; 

    private long totalPalabrasEncontradas;
    private long totalPalabrasDelCorpus; 
}