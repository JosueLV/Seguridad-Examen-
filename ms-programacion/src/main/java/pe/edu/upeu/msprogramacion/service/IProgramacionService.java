package pe.edu.upeu.msprogramacion.service;

import pe.edu.upeu.msprogramacion.dto.ProgramacionRequest;
import pe.edu.upeu.msprogramacion.dto.ProgramacionResponse;

import java.time.LocalDate;
import java.util.List;

public interface IProgramacionService {

    ProgramacionResponse crear(ProgramacionRequest request) throws Exception;

    List<ProgramacionResponse> listar();

    ProgramacionResponse buscarPorId(Long id);

    ProgramacionResponse actualizar(Long id, ProgramacionRequest request);

    void eliminar(Long id);

    // Búsquedas específicas basadas en el repositorio de Programación
    List<ProgramacionResponse> buscarPorIdBus(String idBus);

    List<ProgramacionResponse> buscarPorFecha(LocalDate fecha);

    List<ProgramacionResponse> buscarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin);
}
