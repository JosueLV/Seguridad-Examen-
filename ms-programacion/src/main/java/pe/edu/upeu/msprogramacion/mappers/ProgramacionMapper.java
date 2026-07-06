package pe.edu.upeu.msprogramacion.mappers;

import org.springframework.stereotype.Component;
import pe.edu.upeu.msprogramacion.dto.ProgramacionRequest;
import pe.edu.upeu.msprogramacion.dto.ProgramacionResponse;
import pe.edu.upeu.msprogramacion.entity.ProgramacionEntity;

@Component
public class ProgramacionMapper {

    public ProgramacionEntity toEntity(ProgramacionRequest request) {
        ProgramacionEntity entity = new ProgramacionEntity();
        entity.setIdBus(request.getIdBus());
        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());
        return entity;
    }

    public ProgramacionResponse toResponse(ProgramacionEntity entity) {
        return new ProgramacionResponse(
                entity.getId(),
                entity.getIdBus(),
                entity.getFecha(),
                entity.getHora()
        );
    }

    public void updateEntity(ProgramacionEntity entity, ProgramacionRequest request) {
        entity.setIdBus(request.getIdBus());
        entity.setFecha(request.getFecha());
        entity.setHora(request.getHora());
    }
}