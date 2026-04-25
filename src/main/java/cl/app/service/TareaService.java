package cl.app.service;

import cl.app.model.Tarea;
import cl.app.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {
    @Autowired
    TareaRepository tareaRepository;

    public List<Tarea> listar(){
        return tareaRepository.findAll();
    }

    public Tarea crear(Tarea tarea){
        return tareaRepository.save(tarea);
    }
    public Tarea obtener(Long id){
        return tareaRepository.findById(id).orElseThrow( () -> new RuntimeException("Tarea no encontrada"));
    }
    public Tarea actualizar(Long id, Tarea tarea){
        Tarea existente = obtener(id);
        existente.setDescripcion(tarea.getDescripcion());
        existente.setEstado(tarea.getEstado());
        existente.setPrioridad(tarea.getPrioridad());
        existente.setResponsable(tarea.getResponsable());
        return tareaRepository.save(existente);
    }
    public void eliminar(Long id){
        obtener(id);
        tareaRepository.delete(id);
    }
    public List<Tarea> buscarPorPrioridad(String prioridad){
        return tareaRepository.findAll().stream().filter(t -> t.getPrioridad().equalsIgnoreCase(prioridad)).toList();
    }
}
