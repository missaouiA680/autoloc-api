package tn.esprit.autoloc.autolocapi.web.dto;

import tn.esprit.autoloc.autolocapi.domain.StatutReservation;
import java.time.LocalDate;

public class ReservationResponseDto {

    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
    private String nomClient;
    private String prenomClient;
    private String marqueVehicule;
    private String modeleVehicule;
    private String immatriculationVehicule;

    public ReservationResponseDto() {}

    public Long getIdReservation() { return idReservation; }
    public void setIdReservation(Long idReservation) { this.idReservation = idReservation; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public StatutReservation getStatut() { return statut; }
    public void setStatut(StatutReservation statut) { this.statut = statut; }

    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }

    public String getPrenomClient() { return prenomClient; }
    public void setPrenomClient(String prenomClient) { this.prenomClient = prenomClient; }

    public String getMarqueVehicule() { return marqueVehicule; }
    public void setMarqueVehicule(String marqueVehicule) { this.marqueVehicule = marqueVehicule; }

    public String getModeleVehicule() { return modeleVehicule; }
    public void setModeleVehicule(String modeleVehicule) { this.modeleVehicule = modeleVehicule; }

    public String getImmatriculationVehicule() { return immatriculationVehicule; }
    public void setImmatriculationVehicule(String immatriculationVehicule) { this.immatriculationVehicule = immatriculationVehicule; }
}
