package tn.esprit.onsnagara4cce19.Services;

import tn.esprit.onsnagara4cce19.Domain.Vehicule;
import tn.esprit.onsnagara4cce19.Web.Dto.VehiculeDto;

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
    VehiculeDto toDto(Vehicule vehicule);
    VehiculeDto getVehiculeDtoById(Long id);

}
