package pe.edu.upeu.msreservas.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.msreservas.dto.ReservasRequest;
import pe.edu.upeu.msreservas.dto.ReservasResponse;
import pe.edu.upeu.msreservas.entity.ReservasEntity;

@Component
public class ReservasMapper {

    public ReservasEntity toEntity(ReservasRequest request) {
        ReservasEntity entity = new ReservasEntity();
        entity.setNroReser(request.getNroReser());
        entity.setFechaReser(request.getFechaReser());
        entity.setHoraReser(request.getHoraReser());
        entity.setIdCli(request.getIdCli());
        entity.setIdProg(request.getIdProg());
        entity.setCodDest(request.getCodDest());
        return entity;
    }

    public ReservasResponse toResponse(ReservasEntity entity) {
        return new ReservasResponse(
                entity.getNroReser(),
                entity.getFechaReser(),
                entity.getHoraReser(),
                entity.getIdCli(),
                entity.getIdProg(),
                entity.getCodDest()
        );
    }

    public void updateEntity(ReservasEntity entity, ReservasRequest request) {
        entity.setFechaReser(request.getFechaReser());
        entity.setHoraReser(request.getHoraReser());
        entity.setIdCli(request.getIdCli());
        entity.setIdProg(request.getIdProg());
        entity.setCodDest(request.getCodDest());
    }
}