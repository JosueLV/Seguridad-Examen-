package pe.edu.upeu.msclientes.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "clientes")

public class ClienteEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom_cli", length = 20)
    private String nomCli;

    @Column(name = "ape_cli", length = 30)
    private String apeCli;

    @Column(name = "edad_cli", length = 2)
    private String edadCli;

    @Column(name = "sexo_cli", length = 1)
    private String sexoCli;

    public ClienteEntity() {
    }

    public ClienteEntity(Long id, String nomCli, String apeCli, String edadCli, String sexoCli) {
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