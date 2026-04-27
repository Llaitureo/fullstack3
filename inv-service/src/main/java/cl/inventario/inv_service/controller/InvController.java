package cl.inventario.inv_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.inventario.inv_service.dto.InvDTO;
import cl.inventario.inv_service.model.Inv;
import cl.inventario.inv_service.service.InvService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@RequestMapping("/api/inventario")
@CrossOrigin("*")
public class InvController {
    
    private final InvService invService;

    public InvController(InvService invService) {
        this.invService = invService;
    }

    @GetMapping
    public List<Inv> getInv() {
        return invService.obtenerInventario();
    }

    @GetMapping("/{id}")
    public Inv getInvById(@PathVariable Long id) {
        return invService.obtenerInventarioPorId(id);
    }

    @PostMapping
    public ResponseEntity<Inv> crear(@Valid @RequestBody InvDTO invDTO) {
        Inv nuevoInv = invService.guardarInventario(invDTO);
        return new ResponseEntity<>(nuevoInv, HttpStatus.CREATED); // 201 Created
    }

    @PutMapping("/{id}")
    public ResponseEntity<Inv> actualizar(@PathVariable Long id, @Valid @RequestBody InvDTO invDTO) {
        invDTO.setId(id); 
        Inv actualizado = invService.actualizarInventario(invDTO);
        return ResponseEntity.ok(actualizado); // 200 OK
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        invService.eliminarInventario(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}
