package pe.edu.upeu.msprogramacion.service;

import org.springframework.beans.factory.annotation.Autowired;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import pe.edu.upeu.msprogramacion.dto.ProgramacionRequest;
import pe.edu.upeu.msprogramacion.dto.ProgramacionResponse;
import pe.edu.upeu.msprogramacion.entity.ProgramacionEntity;
import pe.edu.upeu.msprogramacion.mappers.ProgramacionMapper;
import pe.edu.upeu.msprogramacion.repository.ProgramacionRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProgramacionService implements IProgramacionService {

    private final ProgramacionRepository repository;
    private final ProgramacionMapper mapper;

    @Autowired
    public ProgramacionService(ProgramacionRepository repository, ProgramacionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<ProgramacionResponse> listar() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProgramacionResponse buscarPorId(Long id) {
        ProgramacionEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró la programación con ID: " + id));
        return mapper.toResponse(entity);
    }

    @Override
    @CircuitBreaker(name = "programacionCB", fallbackMethod = "fallbackMethod")
    public ProgramacionResponse crear(ProgramacionRequest request) throws Exception {
        ProgramacionEntity entity = mapper.toEntity(request);
        return mapper.toResponse(repository.save(entity));
    }

    public ProgramacionResponse fallbackMethod(ProgramacionRequest request, Exception e) {
        ProgramacionEntity entity = mapper.toEntity(request);
        // Respetamos el límite de 5 caracteres para el idBus configurado anteriormente
        entity.setIdBus("FALLB");
        return mapper.toResponse(entity);
    }

    @Override
    public ProgramacionResponse actualizar(Long id, ProgramacionRequest request) {
        ProgramacionEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró la programación con ID: " + id));
        mapper.updateEntity(entity, request);
        return mapper.toResponse(repository.save(entity));
    }

    @Override
    public void eliminar(Long id) {
        ProgramacionEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró la programación con ID: " + id));

        repository.delete(entity);
    }

    @Override
    public List<ProgramacionResponse> buscarPorIdBus(String idBus) {
        return repository.findByIdBus(idBus)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProgramacionResponse> buscarPorFecha(LocalDate fecha) {
        return repository.findByFecha(fecha)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProgramacionResponse> buscarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        return repository.findByFechaBetween(fechaInicio, fechaFin)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }
}