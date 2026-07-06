package pe.edu.upeu.msclientes.mappers;

import org.springframework.stereotype.Component;
import pe.edu.upeu.msclientes.dto.ClienteRequest;
import pe.edu.upeu.msclientes.dto.ClienteResponse;
import pe.edu.upeu.msclientes.entity.ClienteEntity;

@Component
public class ClienteMapper {

    public ClienteEntity toEntity(ClienteRequest request) {
        ClienteEntity entity = new ClienteEntity();
        entity.setNomCli(request.getNomCli());
        entity.setApeCli(request.getApeCli());
        entity.setEdadCli(request.getEdadCli());
        entity.setSexoCli(request.getSexoCli());
        return entity;
    }

    public ClienteResponse toResponse(ClienteEntity entity) {
        return new ClienteResponse(
                entity.getId(),
                entity.getNomCli(),
                entity.getApeCli(),
                entity.getEdadCli(),
                entity.getSexoCli()
        );
    }

    public void updateEntity(ClienteEntity entity, ClienteRequest request) {
        entity.setNomCli(request.getNomCli());
        entity.setApeCli(request.getApeCli());
        entity.setEdadCli(request.getEdadCli());
        entity.setSexoCli(request.getSexoCli());
    }
}