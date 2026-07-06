package pe.edu.upeu.msreservas.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "reservas")
public class ReservasEntity {

    @Id
    @Column(name = "nro_reser", length = 8, nullable = false)
    private String nroReser;

    @Column(name = "fecha_reser")
    private LocalDate fechaReser;

    @Column(name = "hora_reser")
    private LocalTime horaReser;

    @Column(name = "cod_cli")
    private Long idCli;

    @Column(name = "id_prog")
    private Integer idProg;

    @Column(name = "cod_dest", length = 4)
    private String codDest;

    public ReservasEntity() {
    }

    public ReservasEntity(String nroReser, LocalDate fechaReser, LocalTime horaReser, Long idCli, Integer idProg, String codDest) {
        this.nroReser = nroReser;
        this.fechaReser = fechaReser;
        this.horaReser = horaReser;
        this.idCli = idCli;
        this.idProg = idProg;
        this.codDest = codDest;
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
