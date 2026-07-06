package pe.edu.upeu.msclientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.msclientes.entity.ClienteEntity;
import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {
    // Búsqueda ignorando mayúsculas/minúsculas para el nombre
    List<ClienteEntity> findByNomCliContainingIgnoreCase(String nomCli);

    // Búsqueda ignorando mayúsculas/minúsculas para el apellido
    List<ClienteEntity> findByApeCliContainingIgnoreCase(String apeCli);

}