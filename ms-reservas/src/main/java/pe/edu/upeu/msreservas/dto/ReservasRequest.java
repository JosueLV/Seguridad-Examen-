package pe.edu.upeu.msreservas.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservasRequest {

    @NotBlank(message = "El número de reserva es obligatorio")
    @Size(max = 8, message = "El número de reserva no debe exceder 8 caracteres")
    private String nroReser;

    @NotNull(message = "La fecha de reserva es obligatoria")
    private LocalDate fechaReser;

    @NotNull(message = "La hora de reserva es obligatoria")
    private LocalTime horaReser;

    @NotNull(message = "El ID del cliente es obligatorio")
    private Long idCli;

    @NotNull(message = "El ID de programación es obligatorio")
    private Integer idProg;

    @NotBlank(message = "El código de destino es obligatorio")
    @Size(max = 4, message = "El código de destino no debe exceder 4 caracteres")
    private String codDest;

    public ReservasRequest() {
    }

    public String getNroReser() {
        return nroReser;
    }

    public void setNroReser(String nroReser) {
        this.nroReser = nroReser;
    }

    public LocalDate getFechaReser() {
        return fechaReser;
    }

    public void setFechaReser(LocalDate fechaReser) {
        this.fechaReser = fechaReser;
    }

    public LocalTime getHoraReser() {
        return horaReser;
    }

    public void setHoraReser(LocalTime horaReser) {
        this.horaReser = horaReser;
    }

    public Long getIdCli() {
        return idCli;
    }

    public void setIdCli(Long idCli) {
        this.idCli = idCli;
    }

    public Integer getIdProg() {
        return idProg;
    }

    public void setIdProg(Integer idProg) {
        this.idProg = idProg;
    }

    public String getCodDest() {
        return codDest;
    }

    public void setCodDest(String codDest) {
        this.codDest = codDest;
    }
}
