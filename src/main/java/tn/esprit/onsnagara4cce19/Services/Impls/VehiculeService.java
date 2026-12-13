package tn.esprit.onsnagara4cce19.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.onsnagara4cce19.Domain.Vehicule;
import tn.esprit.onsnagara4cce19.Repositories.IVehiculeRepository;
import tn.esprit.onsnagara4cce19.Services.IVehiculeService;
import tn.esprit.onsnagara4cce19.Domain.Agence;
import tn.esprit.onsnagara4cce19.Repositories.IAgenceRepository;
import tn.esprit.onsnagara4cce19.Domain.Equipement;
import tn.esprit.onsnagara4cce19.Repositories.IEquipementRepository;
import tn.esprit.onsnagara4cce19.Web.Dto.VehiculeDto;
import tn.esprit.onsnagara4cce19.Web.Dto.VehiculeMapper;
import tn.esprit.onsnagara4cce19.Domain.CategorieVehicule;
import java.math.BigDecimal;

import java.util.HashSet;
import java.util.List;

@RequiredArgsConstructor
@Service
public class VehiculeService implements IVehiculeService {


    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final VehiculeMapper vehiculeMapper;

    private Vehicule findVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable avec l'id : " + id));
    }

    private Agence findAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable avec l'id : " + id));
    }

    private Equipement findEquipement(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable avec l'id : " + id));
    }

    @Override
    public Vehicule createVehicule(Vehicule vehicule) {

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {

        return findVehicule(id);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {

        vehiculeRepository.delete(findVehicule(id));
    }

    @Override
    public List<Vehicule> getAllVehicules() {

        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = findVehicule(idVehicule);
        Agence agence = findAgence(idAgence);
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findVehicule(idVehicule);
        Equipement equipement = findEquipement(idEquipement);
        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignVehiculeToAgenceAndEquipement(Long idVehicule, Long idAgence, Long idEquipement) {
        Vehicule vehicule = findVehicule(idVehicule);
        Agence agence = findAgence(idAgence);
        Equipement equipement = findEquipement(idEquipement);
        vehicule.setAgence(agence);
        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = findAgence(idAgence);
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignVehiculeFromAgence(Long idVehicule) {
        Vehicule vehicule = findVehicule(idVehicule);
        vehicule.setAgence(null);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignVehiculeFromEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findVehicule(idVehicule);
        Equipement equipement = findEquipement(idEquipement);
        vehicule.getEquipements().removeIf(e -> e.getIdEquipement().equals(equipement.getIdEquipement()));
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignVehiculeFromAgenceAndEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findVehicule(idVehicule);
        Equipement equipement = findEquipement(idEquipement);
        vehicule.setAgence(null);
        vehicule.getEquipements().removeIf(e -> e.getIdEquipement().equals(equipement.getIdEquipement()));
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addVehiculeWithEquipementAndAssignToAgence(Vehicule vehicule, Long idEquipement, Long idAgence) {
        Equipement equipement = findEquipement(idEquipement);
        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new HashSet<>());
        }
        vehicule.getEquipements().add(equipement);
        Agence agence = findAgence(idAgence);
        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public VehiculeDto getVehiculeDtoById(Long id) {
        return vehiculeMapper.toDto(findVehicule(id));
    }

    @Override
    public List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getVehiculesByCategorieAndTarif(CategorieVehicule categorie,
                                                          BigDecimal tarifMin,
                                                          BigDecimal tarifMax) {
        return vehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, tarifMin, tarifMax);
    }

    @Override
    public List<Vehicule> getVehiculesByCategorieAndAgence(CategorieVehicule categorie,
                                                           String nomAgence) {
        return vehiculeRepository.findByCategorieAndAgenceNomIgnoreCase(categorie, nomAgence);
    }

    // ===== JPQL =====

    @Override
    public List<Vehicule> getVehiculesByCategorieAndNomAgenceJPQL1(CategorieVehicule categorie, String nomAgence) {
        return vehiculeRepository.findVehiculesByCategorieAndNomAgenceJPQL1(categorie, nomAgence);
    }

    @Override
    public List<Vehicule> getVehiculesByCategorieAndNomAgenceJPQL2(CategorieVehicule categorie, String nomAgence) {
        return vehiculeRepository.findVehiculesByCategorieAndNomAgenceJPQL2(categorie, nomAgence);
    }

    @Override
    public List<Vehicule> getVehiculesReservesByEmailClientJPQL1(String email) {
        return vehiculeRepository.findVehiculesReservesByEmailClientJPQL1(email);
    }

    @Override
    public List<Vehicule> getVehiculesReservesByEmailClientJPQL2(String email) {
        return vehiculeRepository.findVehiculesReservesByEmailClientJPQL2(email);
    }
}