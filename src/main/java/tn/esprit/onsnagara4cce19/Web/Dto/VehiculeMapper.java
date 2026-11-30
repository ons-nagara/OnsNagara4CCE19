package tn.esprit.onsnagara4cce19.Web.Dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.onsnagara4cce19.Domain.Equipement;
import tn.esprit.onsnagara4cce19.Domain.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    // Entité -> DTO de réponse
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeDto toDto(Vehicule vehicule);

    List<VehiculeDto> toDtoList(List<Vehicule> vehicules);

    // DTO de requête -> Entité
    @Mapping(target = "agence", ignore = true)
    Vehicule toEntity(VehiculeRequestDto dto);

    Equipement toEntity(EquipementRequestDto dto);
}