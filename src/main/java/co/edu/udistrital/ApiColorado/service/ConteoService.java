package co.edu.udistrital.ApiColorado.service;

import co.edu.udistrital.ApiColorado.model.ConteoResultado;
import co.edu.udistrital.ApiColorado.model.Palabra;
import co.edu.udistrital.ApiColorado.model.Texto;
import co.edu.udistrital.ApiColorado.repository.DiccionarioRepository;
import co.edu.udistrital.ApiColorado.repository.TextoRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ConteoService {

    private final DiccionarioRepository diccionarioRepo;
    private final TextoRepository textoRepo;

    public ConteoService(DiccionarioRepository d, TextoRepository t) {
        this.diccionarioRepo = d;
        this.textoRepo = t;
    }

    public ConteoResultado analizarTextos() {
        // Carga segura de datos
        List<Palabra> dic = diccionarioRepo.findAll() != null ? diccionarioRepo.findAll() : Collections.emptyList();
        List<Texto> txts = textoRepo.findAll() != null ? textoRepo.findAll() : Collections.emptyList();

        // Mapa inicial
        Map<String, Long> conteo = dic.stream()
            .map(Palabra::getTermino)
            .collect(Collectors.toMap(k -> k, v -> 0L, (a, b) -> a, HashMap::new));

        long totalCorpus = 0;
        long encontradosTemp = 0;

        // Proceso de conteo
        for (Texto t : txts) {
            if (t.getCuerpo() == null) continue;
            
            String normalizado = t.getCuerpo().toLowerCase(Locale.ROOT)
                    .replaceAll("[^a-z0-9áéíóúüñ\\s]", " ");
            
            String[] palabras = normalizado.split("\\s+");
            totalCorpus += palabras.length;

            for (String p : palabras) {
                String limpia = p.trim();
                if (conteo.containsKey(limpia)) {
                    conteo.put(limpia, conteo.get(limpia) + 1);
                    encontradosTemp++;
                }
            }
        }

        // Variable FINAL para usar en la lambda (Soluciona tu error de compilación)
        final long totalEncontrados = encontradosTemp;
        
        // Cálculo de Porcentajes
        Map<String, Double> porcentajes = new HashMap<>();
        if (totalEncontrados > 0) {
            conteo.forEach((k, v) -> {
                porcentajes.put(k, (v * 100.0) / totalEncontrados);
            });
        }

        return new ConteoResultado(conteo, porcentajes, totalEncontrados, totalCorpus);
    }
}