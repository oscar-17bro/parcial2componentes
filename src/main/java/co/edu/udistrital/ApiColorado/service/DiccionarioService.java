package co.edu.udistrital.ApiColorado.service;

import co.edu.udistrital.ApiColorado.model.Palabra;
import co.edu.udistrital.ApiColorado.repository.DiccionarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Locale;

@Service
public class DiccionarioService {
    private final DiccionarioRepository repository;

    public DiccionarioService(DiccionarioRepository repository) {
        this.repository = repository;
    }

    public List<Palabra> agregarPalabra(Palabra nueva) {
        List<Palabra> lista = repository.findAll();
        String termino = nueva.getTermino().toLowerCase(Locale.ROOT);
        
        if (lista.stream().noneMatch(p -> p.getTermino().equals(termino))) {
            lista.add(new Palabra(termino));
            repository.save(lista);
        }
        return lista;
    }

    // ESTE ES EL MÉTODO QUE BUSCAS:
    public List<Palabra> obtenerTodos() { 
        return repository.findAll(); 
    }
}