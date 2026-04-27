package cl.inventario.inv_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import cl.inventario.inv_service.dto.InvDTO;
import cl.inventario.inv_service.model.Inv;
import cl.inventario.inv_service.repository.InvRepository;

@Service
@Validated
public class InvService {
    @Autowired
    private InvRepository repository;

    public InvService(InvRepository repository) {
        this.repository = repository;
    }

    
    public InvRepository getRepository() {
        return repository;
    }

    // métodos para manejar la lógica de negocio relacionada con el inventario

    public List<Inv> obtenerInventario(){
        return repository.findAll();
    }
    
    public Inv obtenerInventarioPorId(Long id){
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("El inventario con ID " + id + " no existe."));
    }

    public Inv guardarInventario(InvDTO invDTO){
        if (invDTO.getId() != null && repository.existsById(invDTO.getId())) {
            throw new IllegalArgumentException("El inventario con ID " + invDTO.getId() + " ya existe.");
        }else{
            // Convertir InvDTO a Inv
            Inv inv = new Inv();

            inv.setNombre(invDTO.getNombre());
            inv.setDescripcion(invDTO.getDescripcion());
            inv.setCantidad(invDTO.getCantidad());
            inv.setPrecio(invDTO.getPrecio());
            return repository.save(inv);
        }
    }

    public Inv actualizarInventario(InvDTO invDTO){

        return repository.findById(invDTO.getId()).map(invExistente -> {
        
        invExistente.setNombre(invDTO.getNombre());
        invExistente.setDescripcion(invDTO.getDescripcion());
        invExistente.setCantidad(invDTO.getCantidad());
        invExistente.setPrecio(invDTO.getPrecio());

        return repository.save(invExistente);
        
        }).orElseThrow(() -> new IllegalArgumentException("El inventario con ID " + invDTO.getId() + " no existe."));
    }

    public void eliminarInventario(Long id){
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new IllegalArgumentException("El inventario con ID " + id + " no existe.");
        }
    }

}

