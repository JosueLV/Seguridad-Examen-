package pe.edu.upeu.msreservas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.msreservas.entity.ReservasEntity;

import java.util.List;

@Repository
public interface ReservasRepository extends JpaRepository<ReservasEntity, String> {

    // Buscar todas las reservas que pertenecen a un cliente específico (ID de ms-cliente)
    List<ReservasEntity> findByIdCli(Long idCli);

    // Buscar reservas asociadas a un destino específico
    List<ReservasEntity> findByCodDest(String codDest);

    // Verificar si existe una reserva mediante su número de reserva
    boolean existsByNroReser(String nroReser);
}
