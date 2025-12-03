package co.edu.udistrital.ApiColorado.repository;

import co.edu.udistrital.ApiColorado.model.Palabra;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DiccionarioRepository {

    private final JSONHelper jsonHelper;
    private static final String DICCIONARIO_PATH = "data/diccionario.json";

    public DiccionarioRepository(JSONHelper jsonHelper) {
        this.jsonHelper = jsonHelper;
    }

    public List<Palabra> findAll() {
        return jsonHelper.loadData(DICCIONARIO_PATH, new TypeReference<List<Palabra>>() {});
    }

    public void save(List<Palabra> diccionario) {
        jsonHelper.saveData(DICCIONARIO_PATH, diccionario);
    }
}