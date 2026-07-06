package pe.edu.upeu.msclientes.dto;

public class ClienteResponse {

    private Long id;
    private String nomCli;
    private String apeCli;
    private String edadCli;
    private String sexoCli;

    public ClienteResponse() {
    }

    public ClienteResponse(Long id, String nomCli, String apeCli, String edadCli, String sexoCli) {
        this.id = id;
        this.nomCli = nomCli;
        this.apeCli = apeCli;
        this.edadCli = edadCli;
        this.sexoCli = sexoCli;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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