package cl.app.repository;

import cl.app.model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository

public class TareaRepository {

    private Map<Long, Tarea> data = new HashMap<>();

    public List<Tarea> findAll(){
        return new ArrayList<>(data.values());
    }

    public Optional<Tarea> findById(Long id){
        return Optional.ofNullable(data.get(id));
    }

    public Tarea save(Tarea tarea){
        data.put(tarea.getId(), tarea);
        return tarea;
    }

    public void delete(Long id){
        data.remove(id);
    }
}

