package tn.esprit.onsnagara4cce19.Services;

import tn.esprit.onsnagara4cce19.Domain.CategorieVehicule;
import tn.esprit.onsnagara4cce19.Domain.Vehicule;
import tn.esprit.onsnagara4cce19.Web.Dto.VehiculeDto;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule createVehicule(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence);
    Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement);
    Vehicule assignVehiculeToAgenceAndEquipement(Long idVehicule, Long idAgence, Long idEquipement);
    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence);
    Vehicule unassignVehiculeFromAgence(Long idVehicule);
    Vehicule unassignVehiculeFromEquipement(Long idVehicule, Long idEquipement);
    Vehicule unassignVehiculeFromAgenceAndEquipement(Long idVehicule, Long idEquipement);
    Vehicule addVehiculeWithEquipementAndAssignToAgence(Vehicule vehicule, Long idEquipement, Long idAgence);
    VehiculeDto getVehiculeDtoById(Long id);
    List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);
    List<Vehicule> getVehiculesByCategorieAndTarif(CategorieVehicule categorie, BigDecimal tarifMin, BigDecimal tarifMax);
    List<Vehicule> getVehiculesByCategorieAndAgence(CategorieVehicule categorie, String nomAgence);

    // JPQL
    List<Vehicule> getVehiculesByCategorieAndNomAgenceJPQL1(CategorieVehicule categorie, String nomAgence);
    List<Vehicule> getVehiculesByCategorieAndNomAgenceJPQL2(CategorieVehicule categorie, String nomAgence);
    List<Vehicule> getVehiculesReservesByEmailClientJPQL1(String email);
    List<Vehicule> getVehiculesReservesByEmailClientJPQL2(String email);
}