package pe.edu.upeu.msprogramacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.msprogramacion.entity.ProgramacionEntity;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProgramacionRepository extends JpaRepository<ProgramacionEntity, Long> {

    // Buscar programaciones por el código/ID del bus
    List<ProgramacionEntity> findByIdBus(String idBus);

    // Buscar programaciones para una fecha específica
    List<ProgramacionEntity> findByFecha(LocalDate fecha);

    // Buscar programaciones dentro de un rango de fechas (ideal para itinerarios)
    List<ProgramacionEntity> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin);
}