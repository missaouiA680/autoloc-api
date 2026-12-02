package tn.esprit.autoloc.autolocapi.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autolocapi.domain.Reservation;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(source = "client.nom",                  target = "nomClient")
    @Mapping(source = "client.prenom",               target = "prenomClient")
    @Mapping(source = "vehicule.marque",             target = "marqueVehicule")
    @Mapping(source = "vehicule.modele",             target = "modeleVehicule")
    @Mapping(source = "vehicule.immatriculation",    target = "immatriculationVehicule")
    ReservationResponseDto toResponseDto(Reservation reservation);
}
