package tn.esprit.autoloc.autolocapi.web.dto;

public class ClientResponseDto {

    private Long idClient;
    private String nom;
    private String prenom;
    private String telephone;

    public ClientResponseDto() {}

    public ClientResponseDto(Long idClient, String nom, String prenom, String telephone) {
        this.idClient = idClient;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
    }

    public Long getIdClient() { return idClient; }
    public void setIdClient(Long idClient) { this.idClient = idClient; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
}
