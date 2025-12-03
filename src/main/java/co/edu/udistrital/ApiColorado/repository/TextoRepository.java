package co.edu.udistrital.ApiColorado.repository;

import co.edu.udistrital.ApiColorado.model.Texto;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TextoRepository {

    private final JSONHelper jsonHelper;
    private static final String TEXTOS_PATH = "data/textos.json";

    public TextoRepository(JSONHelper jsonHelper) {
        this.jsonHelper = jsonHelper;
    }

    public List<Texto> findAll() {
        return jsonHelper.loadData(TEXTOS_PATH, new TypeReference<List<Texto>>() {});
    }

    public void save(List<Texto> textos) {
        jsonHelper.saveData(TEXTOS_PATH, textos);
    }
}