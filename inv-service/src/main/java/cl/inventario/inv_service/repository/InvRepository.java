package cl.inventario.inv_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.inventario.inv_service.model.Inv;

public interface InvRepository extends JpaRepository<Inv, Long> {
}
