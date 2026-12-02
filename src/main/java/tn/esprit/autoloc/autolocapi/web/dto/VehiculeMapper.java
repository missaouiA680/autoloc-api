package tn.esprit.autoloc.autolocapi.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "tarifJournalier", expression = "java(vehicule.getTarifJournalier() + \" DT/j\")")
    VehiculeDTO toDto(Vehicule vehicule);
}
