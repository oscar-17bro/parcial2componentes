package co.edu.udistrital.ApiColorado.service;

import co.edu.udistrital.ApiColorado.model.Texto;
import co.edu.udistrital.ApiColorado.repository.TextoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class TextoService {
    private final TextoRepository repository;

    public TextoService(TextoRepository repository) { this.repository = repository; }

    public List<Texto> agregarTexto(Texto nuevo) {
        List<Texto> lista = repository.findAll();
        if (nuevo.getId() == null || nuevo.getId().isEmpty()) {
            nuevo.setId(UUID.randomUUID().toString());
        }
        lista.add(nuevo);
        repository.save(lista);
        return lista;
    }
    public List<Texto> obtenerTodos() { return repository.findAll(); }
}