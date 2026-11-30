package tn.esprit.onsnagara4cce19.Web.Dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.onsnagara4cce19.Domain.CategorieVehicule;
import tn.esprit.onsnagara4cce19.Domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class VehiculeRequestDto {

    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private StatutVehicule statut;
    private AgenceRequestDto agence;
    private List<EquipementRequestDto> equipements;
}