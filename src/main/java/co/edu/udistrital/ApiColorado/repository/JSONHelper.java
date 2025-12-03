package co.edu.udistrital.ApiColorado.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Component
public class JSONHelper {

    private final ObjectMapper mapper = new ObjectMapper();

    public <T> List<T> loadData(String path, TypeReference<List<T>> typeRef) {
        File file = new File(path);
        try {
            if (file.exists() && file.length() > 0) {
                return mapper.readValue(file, typeRef);
            }
        } catch (Exception e) {
            System.err.println("Error al leer JSON " + path + ": " + e.getMessage());
        }
        return new ArrayList<>();
    }

    public <T> void saveData(String path, List<T> data) {
        try {
            mapper.writeValue(new File(path), data);
        } catch (Exception e) {
            System.err.println("Error al escribir JSON " + path + ": " + e.getMessage());
        }
    }
}