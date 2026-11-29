package tn.esprit.onsnagara4cce19.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.onsnagara4cce19.Domain.Vehicule;
import tn.esprit.onsnagara4cce19.Services.Impls.VehiculeService;
import tn.esprit.onsnagara4cce19.Web.Dto.VehiculeDto;

import java.util.List;

@Tag(name = "Gestion des véhicules", description = "CRUD de l'entité Vehicule")
@RequiredArgsConstructor
@RequestMapping("/vehicules")
@RestController
public class VehiculeRestController {
    private final VehiculeService vehiculeService;

    @Operation(summary = "Récupérer la liste complète des véhicules")
    @GetMapping
    public List<Vehicule> findAll() {
        return vehiculeService.getAllVehicules();
    }

    @Operation(summary = "Récupérer un véhicule par son identifiant")
    @GetMapping("/{id}")
    public Vehicule findById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping
    public Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.createVehicule(vehicule);
    }

    @Operation(summary = "Modifier un véhicule")
    @PutMapping
    public Vehicule update(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @Operation(summary = "Supprimer un véhicule par son identifiant")
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @Operation(summary = "Affecter un véhicule à une agence")
    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public Vehicule assignVehiculeToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.assignVehiculeToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Affecter un véhicule à un équipement")
    @PutMapping("/{idVehicule}/equipement/{idEquipement}")
    public Vehicule assignVehiculeToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.assignVehiculeToEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Affecter un véhicule à une agence et à un équipement")
    @PutMapping("/agence/{idAgence}/equipement/{idEquipement}")
    public Vehicule assignVehiculeToAgenceAndEquipement(@RequestBody Long idVehicule,
                                                        @PathVariable Long idAgence,
                                                        @PathVariable Long idEquipement) {
        return vehiculeService.assignVehiculeToAgenceAndEquipement(idVehicule, idAgence, idEquipement);
    }

    @Operation(summary = "Ajouter un nouveau véhicule et l'affecter à une agence")
    @PostMapping("/agence/{idAgence}")
    public Vehicule addVehiculeAndAssignToAgence(@RequestBody Vehicule vehicule,
                                                 @PathVariable Long idAgence) {
        return vehiculeService.addVehiculeAndAssignToAgence(vehicule, idAgence);
    }

    @Operation(summary = "Désaffecter un véhicule de son agence")
    @PutMapping("/{idVehicule}/desaffecter-agence")
    public Vehicule unassignVehiculeFromAgence(@PathVariable Long idVehicule) {
        return vehiculeService.unassignVehiculeFromAgence(idVehicule);
    }

    @Operation(summary = "Désaffecter un véhicule d'un équipement")
    @PutMapping("/{idVehicule}/desaffecter-equipement/{idEquipement}")
    public Vehicule unassignVehiculeFromEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.unassignVehiculeFromEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Désaffecter un véhicule de son agence et d'un équipement")
    @PutMapping("/desaffecter-agence-equipement/{idEquipement}")
    public Vehicule unassignVehiculeFromAgenceAndEquipement(@RequestBody Long idVehicule,
                                                            @PathVariable Long idEquipement) {
        return vehiculeService.unassignVehiculeFromAgenceAndEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Ajouter un véhicule avec un équipement et l'affecter à une agence")
    @PostMapping("/equipement/{idEquipement}/agence/{idAgence}")
    public Vehicule addVehiculeWithEquipementAndAssignToAgence(@RequestBody Vehicule vehicule,
                                                               @PathVariable Long idEquipement,
                                                               @PathVariable Long idAgence) {
        return vehiculeService.addVehiculeWithEquipementAndAssignToAgence(vehicule, idEquipement, idAgence);
    }

    @GetMapping("/dto/{id}")
    public VehiculeDto getVehiculeDtoById(@PathVariable Long id) {
        return vehiculeService.getVehiculeDtoById(id);
    }

}