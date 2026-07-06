package pe.edu.upeu.msclientes.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upeu.msclientes.dto.ClienteRequest;
import pe.edu.upeu.msclientes.dto.ClienteResponse;
import pe.edu.upeu.msclientes.entity.ClienteEntity;
import pe.edu.upeu.msclientes.mappers.ClienteMapper;
import pe.edu.upeu.msclientes.repository.ClienteRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService implements  IClienteService {

    private final ClienteRepository repository;
    private final ClienteMapper mapper;

    @Autowired
    public ClienteService(ClienteRepository repository, ClienteMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<ClienteResponse> listar() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ClienteResponse buscarPorId(Long id) {
        ClienteEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el cliente con ID: " + id)); // O usa tu ClienteNotFoundException
        return mapper.toResponse(entity);
    }

    @Override
    @CircuitBreaker(name = "clientesCB", fallbackMethod = "fallbackMethod")
    public ClienteResponse crear(ClienteRequest request) throws Exception {
        ClienteEntity entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public ClienteResponse fallbackMethod(ClienteRequest request, Exception e) {
        ClienteEntity entity = mapper.toEntity(request);
        entity.setNomCli("FALLBACK");
        return mapper.toResponse(entity);
    }

    @Override
    public ClienteResponse actualizar(Long id, ClienteRequest request) {
        ClienteEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el cliente con ID: " + id));
        mapper.updateEntity(entity, request);
        return mapper.toResponse(repository.save(entity));
    }

    @Override
    public void eliminar(Long id) {
        ClienteEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el cliente con ID: " + id));

        repository.delete(entity);
    }

    @Override
    public List<ClienteResponse> buscarPorNomCli(String nomCli) {
        return repository.findByNomCliContainingIgnoreCase(nomCli)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ClienteResponse> buscarPorApeCli(String apeCli) {
        return repository.findByApeCliContainingIgnoreCase(apeCli)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

}