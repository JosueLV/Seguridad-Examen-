package pe.edu.upeu.msreservas.service;
import pe.edu.upeu.msreservas.dto.ReservasRequest;
import org.springframework.stereotype.Service;
import pe.edu.upeu.msreservas.client.ServicioExternoClient; // Asegúrate de importar tu cliente
import pe.edu.upeu.msreservas.dto.ReservasResponse;
import pe.edu.upeu.msreservas.entity.ReservasEntity;
import pe.edu.upeu.msreservas.errors.ReservasNotFoundException;
import pe.edu.upeu.msreservas.mapper.ReservasMapper;
import pe.edu.upeu.msreservas.repository.ReservasRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservasService {

    private final ReservasRepository reservasRepository;
    private final ReservasMapper reservasMapper;
    private final ServicioExternoClient servicioExternoClient;

    public ReservasService(ReservasRepository reservasRepository,
                           ReservasMapper reservasMapper,
                           ServicioExternoClient servicioExternoClient) {
        this.reservasRepository = reservasRepository;
        this.reservasMapper = reservasMapper;
        this.servicioExternoClient = servicioExternoClient;
    }

    public String obtenerInformacionAdicional(Long id) {
        return servicioExternoClient.obtenerDatosDeOtroMicroservicio(id);
    }

    public List<ReservasResponse> listar() {
        return reservasRepository.findAll()
                .stream()
                .map(reservasMapper::toResponse)
                .collect(Collectors.toList());
    }

    public ReservasResponse buscarPorId(String nroReser) {
        ReservasEntity entity = reservasRepository.findById(nroReser)
                .orElseThrow(() -> new ReservasNotFoundException("No se encontró la reserva con número: " + nroReser));
        return reservasMapper.toResponse(entity);
    }

    public ReservasResponse crear(ReservasRequest dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Los datos de la reserva no pueden ser nulos");
        }

        // Validamos usando el nuevo ID nroReser
        if (reservasRepository.existsById(dto.getNroReser())) {
            throw new IllegalArgumentException("Ya existe una reserva con el número: " + dto.getNroReser());
        }

        ReservasEntity entity = reservasMapper.toEntity(dto);
        return reservasMapper.toResponse(reservasRepository.save(entity));
    }

    public List<ReservasResponse> buscarPorIdCli(Long idCli) {
        if (idCli == null) {
            throw new IllegalArgumentException("El ID del cliente no puede ser nulo");
        }
        return reservasRepository.findByIdCli(idCli)
                .stream()
                .map(reservasMapper::toResponse)
                .collect(Collectors.toList());
    }

    public ReservasResponse actualizar(String nroReser, ReservasRequest dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Los datos a actualizar no pueden ser nulos");
        }

        ReservasEntity e = reservasRepository.findById(nroReser)
                .orElseThrow(() -> new ReservasNotFoundException("No se puede actualizar. No se encontró la reserva con número: " + nroReser));

        // Usamos el método updateEntity del mapper
        reservasMapper.updateEntity(e, dto);

        return reservasMapper.toResponse(reservasRepository.save(e));
    }

    public void eliminar(String nroReser) {
        if (!reservasRepository.existsById(nroReser)) {
            throw new ReservasNotFoundException("No se puede eliminar. No existe la reserva con número: " + nroReser);
        }
        reservasRepository.deleteById(nroReser);
    }
}