package tn.esprit.onsnagara4cce19.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.onsnagara4cce19.Domain.Vehicule;
import tn.esprit.onsnagara4cce19.Services.IVehiculeService;
import tn.esprit.onsnagara4cce19.Web.Dto.VehiculeDto;
import tn.esprit.onsnagara4cce19.Web.Dto.VehiculeMapper;
import tn.esprit.onsnagara4cce19.Web.Dto.VehiculeRequestDto;
import tn.esprit.onsnagara4cce19.Domain.CategorieVehicule;
import java.math.BigDecimal;

import java.util.List;

@Tag(name = "Gestion des véhicules", description = "CRUD de l'entité Vehicule")
@RequiredArgsConstructor
@RequestMapping("/vehicules")
@RestController
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    @Operation(summary = "Ajouter un véhicule")
    @ApiResponse(responseCode = "201", description = "Véhicule créé")
    @PostMapping
    public ResponseEntity<VehiculeDto> create(@RequestBody VehiculeRequestDto request) {
        Vehicule created = vehiculeService.createVehicule(vehiculeMapper.toEntity(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeMapper.toDto(created));
    }

    @Operation(summary = "Récupérer un véhicule par son identifiant")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @GetMapping("/{id}")
    public VehiculeDto findById(@PathVariable Long id) {
        return vehiculeService.getVehiculeDtoById(id);
    }

    @Operation(summary = "Récupérer la liste complète des véhicules")
    @GetMapping
    public List<VehiculeDto> findAll() {
        return vehiculeMapper.toDtoList(vehiculeService.getAllVehicules());
    }

    @Operation(summary = "Récupérer les véhicules par catégorie")
    @GetMapping("/categorie/{categorie}")
    public List<VehiculeDto> getVehiculesByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeMapper.toDtoList(vehiculeService.getVehiculesByCategorie(categorie));
    }

    @Operation(summary = "Récupérer les véhicules par catégorie et tranche de tarif")
    @GetMapping("/categorie/{categorie}/tarif/{min}/{max}")
    public List<VehiculeDto> getVehiculesByCategorieAndTarif(@PathVariable CategorieVehicule categorie,
                                                             @PathVariable BigDecimal min,
                                                             @PathVariable BigDecimal max) {
        return vehiculeMapper.toDtoList(
                vehiculeService.getVehiculesByCategorieAndTarif(categorie, min, max));
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @PutMapping("/{id}")
    public VehiculeDto update(@PathVariable Long id,
                              @RequestBody VehiculeRequestDto request) {
        vehiculeService.getVehiculeById(id); // lève 404 si inexistant
        Vehicule entity = vehiculeMapper.toEntity(request);
        entity.setIdVehicule(id);
        return vehiculeMapper.toDto(vehiculeService.updateVehicule(entity));
    }

    @Operation(summary = "Supprimer un véhicule par son identifiant")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
        return ResponseEntity.noContent().build();
    }

    // ===== Agence / Equipement =====

    @Operation(summary = "Affecter un véhicule à une agence")
    @ApiResponse(responseCode = "404", description = "Véhicule ou agence introuvable")
    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public VehiculeDto assignVehiculeToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeMapper.toDto(vehiculeService.assignVehiculeToAgence(idVehicule, idAgence));
    }

    @Operation(summary = "Affecter un véhicule à un équipement")
    @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    @PutMapping("/{idVehicule}/equipement/{idEquipement}")
    public VehiculeDto assignVehiculeToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(vehiculeService.assignVehiculeToEquipement(idVehicule, idEquipement));
    }

    @Operation(summary = "Affecter un véhicule à une agence et à un équipement")
    @ApiResponse(responseCode = "404", description = "Véhicule, agence ou équipement introuvable")
    @PutMapping("/agence/{idAgence}/equipement/{idEquipement}")
    public VehiculeDto assignVehiculeToAgenceAndEquipement(@RequestBody Long idVehicule,
                                                           @PathVariable Long idAgence,
                                                           @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(
                vehiculeService.assignVehiculeToAgenceAndEquipement(idVehicule, idAgence, idEquipement));
    }

    @Operation(summary = "Ajouter un nouveau véhicule et l'affecter à une agence")
    @ApiResponse(responseCode = "201", description = "Véhicule créé et affecté")
    @PostMapping("/agence/{idAgence}")
    public ResponseEntity<VehiculeDto> addVehiculeAndAssignToAgence(@RequestBody VehiculeRequestDto request,
                                                                    @PathVariable Long idAgence) {
        Vehicule created = vehiculeService.addVehiculeAndAssignToAgence(vehiculeMapper.toEntity(request), idAgence);
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeMapper.toDto(created));
    }

    @Operation(summary = "Désaffecter un véhicule de son agence")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @PutMapping("/{idVehicule}/desaffecter-agence")
    public VehiculeDto unassignVehiculeFromAgence(@PathVariable Long idVehicule) {
        return vehiculeMapper.toDto(vehiculeService.unassignVehiculeFromAgence(idVehicule));
    }

    @Operation(summary = "Désaffecter un véhicule d'un équipement")
    @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    @PutMapping("/{idVehicule}/desaffecter-equipement/{idEquipement}")
    public VehiculeDto unassignVehiculeFromEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(vehiculeService.unassignVehiculeFromEquipement(idVehicule, idEquipement));
    }

    @Operation(summary = "Désaffecter un véhicule de son agence et d'un équipement")
    @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    @PutMapping("/desaffecter-agence-equipement/{idEquipement}")
    public VehiculeDto unassignVehiculeFromAgenceAndEquipement(@RequestBody Long idVehicule,
                                                               @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(
                vehiculeService.unassignVehiculeFromAgenceAndEquipement(idVehicule, idEquipement));
    }

    @Operation(summary = "Ajouter un véhicule avec un équipement et l'affecter à une agence")
    @ApiResponse(responseCode = "201", description = "Véhicule créé et affecté")
    @PostMapping("/equipement/{idEquipement}/agence/{idAgence}")
    public ResponseEntity<VehiculeDto> addVehiculeWithEquipementAndAssignToAgence(@RequestBody VehiculeRequestDto request,
                                                                                  @PathVariable Long idEquipement,
                                                                                  @PathVariable Long idAgence) {
        Vehicule created = vehiculeService.addVehiculeWithEquipementAndAssignToAgence(
                vehiculeMapper.toEntity(request), idEquipement, idAgence);
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeMapper.toDto(created));
    }

    @Operation(summary = "Récupérer les véhicules par catégorie et nom d'agence")
    @GetMapping("/categorie/{categorie}/agence/{nomAgence}")
    public List<VehiculeDto> getVehiculesByCategorieAndAgence(@PathVariable CategorieVehicule categorie,
                                                              @PathVariable String nomAgence) {
        return vehiculeMapper.toDtoList(
                vehiculeService.getVehiculesByCategorieAndAgence(categorie, nomAgence));
    }

    // ===== JPQL a) =====

    @Operation(summary = "JPQL (écriture 1) : véhicules d'une catégorie dans une agence donnée")
    @GetMapping("/jpql1/categorie/{categorie}/agence/{nomAgence}")
    public List<VehiculeDto> getVehiculesByCategorieAndNomAgenceJPQL1(@PathVariable CategorieVehicule categorie,
                                                                      @PathVariable String nomAgence) {
        return vehiculeMapper.toDtoList(
                vehiculeService.getVehiculesByCategorieAndNomAgenceJPQL1(categorie, nomAgence));
    }

    @Operation(summary = "JPQL (écriture 2) : véhicules d'une catégorie dans une agence donnée")
    @GetMapping("/jpql2/categorie/{categorie}/agence/{nomAgence}")
    public List<VehiculeDto> getVehiculesByCategorieAndNomAgenceJPQL2(@PathVariable CategorieVehicule categorie,
                                                                      @PathVariable String nomAgence) {
        return vehiculeMapper.toDtoList(
                vehiculeService.getVehiculesByCategorieAndNomAgenceJPQL2(categorie, nomAgence));
    }

    // ===== JPQL b) =====

    @Operation(summary = "JPQL (écriture 1) : véhicules réservés par un client (email)")
    @GetMapping("/jpql1/reserves")
    public List<VehiculeDto> getVehiculesReservesByEmailClientJPQL1(@RequestParam String email) {
        return vehiculeMapper.toDtoList(vehiculeService.getVehiculesReservesByEmailClientJPQL1(email));
    }

    @Operation(summary = "JPQL (écriture 2) : véhicules réservés par un client (email)")
    @GetMapping("/jpql2/reserves")
    public List<VehiculeDto> getVehiculesReservesByEmailClientJPQL2(@RequestParam String email) {
        return vehiculeMapper.toDtoList(vehiculeService.getVehiculesReservesByEmailClientJPQL2(email));
    }

}