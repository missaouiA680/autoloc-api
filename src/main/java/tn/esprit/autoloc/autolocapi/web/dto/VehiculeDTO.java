package tn.esprit.autoloc.autolocapi.web.dto;

import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;

public class VehiculeDTO {

    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private String tarifJournalier;
    private StatutVehicule statut;

    public VehiculeDTO() {}

    public VehiculeDTO(String immatriculation, String marque, String modele,
                       CategorieVehicule categorie, String tarifJournalier,
                       StatutVehicule statut) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.categorie = categorie;
        this.tarifJournalier = tarifJournalier;
        this.statut = statut;
    }

    public String getImmatriculation() { return immatriculation; }
    public void setImmatriculation(String immatriculation) { this.immatriculation = immatriculation; }

    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }

    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }

    public CategorieVehicule getCategorie() { return categorie; }
    public void setCategorie(CategorieVehicule categorie) { this.categorie = categorie; }

    public String getTarifJournalier() { return tarifJournalier; }
    public void setTarifJournalier(String tarifJournalier) { this.tarifJournalier = tarifJournalier; }

    public StatutVehicule getStatut() { return statut; }
    public void setStatut(StatutVehicule statut) { this.statut = statut; }
}
