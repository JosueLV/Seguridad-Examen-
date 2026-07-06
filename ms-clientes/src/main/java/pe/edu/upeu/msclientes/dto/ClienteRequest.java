package pe.edu.upeu.msclientes.dto;

import jakarta.validation.constraints.*;

public class ClienteRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 20, message = "El nombre no debe exceder 20 caracteres")
    private String nomCli;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 30, message = "El apellido no debe exceder 30 caracteres")
    private String apeCli;

    @NotBlank(message = "La edad es obligatoria")
    @Size(max = 2, message = "La edad no debe exceder 2 caracteres")
    private String edadCli;

    @NotBlank(message = "El sexo es obligatorio")
    @Size(max = 1, message = "El sexo debe tener 1 carácter")
    private String sexoCli;

    public ClienteRequest() {
    }

    public ClienteRequest(String nomCli, String apeCli, String edadCli, String sexoCli) {
        this.nomCli = nomCli;
        this.apeCli = apeCli;
        this.edadCli = edadCli;
        this.sexoCli = sexoCli;
    }

    public String getNomCli() {
        return nomCli;
    }

    public void setNomCli(String nomCli) {
        this.nomCli = nomCli;
    }

    public String getApeCli() {
        return apeCli;
    }

    public void setApeCli(String apeCli) {
        this.apeCli = apeCli;
    }

    public String getEdadCli() {
        return edadCli;
    }

    public void setEdadCli(String edadCli) {
        this.edadCli = edadCli;
    }

    public String getSexoCli() {
        return sexoCli;
    }

    public void setSexoCli(String sexoCli) {
        this.sexoCli = sexoCli;
    }
}