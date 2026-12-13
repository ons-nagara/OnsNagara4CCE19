package tn.esprit.onsnagara4cce19.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.onsnagara4cce19.Domain.CategorieVehicule;
import tn.esprit.onsnagara4cce19.Domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie,
                                                            BigDecimal tarifMin,
                                                            BigDecimal tarifMax);
    List<Vehicule> findByCategorieAndAgenceNomIgnoreCase(CategorieVehicule categorie,
                                                         String nomAgence);

    // ===== JPQL a) véhicules d'une catégorie dans une agence (par nom) =====

    // Écriture 1 : navigation implicite (v.agence.nom)
    @Query("SELECT v FROM Vehicule v WHERE v.categorie = :categorie AND v.agence.nom = :nomAgence")
    List<Vehicule> findVehiculesByCategorieAndNomAgenceJPQL1(@Param("categorie") CategorieVehicule categorie,
                                                             @Param("nomAgence") String nomAgence);

    // Écriture 2 : jointure explicite (JOIN)
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE v.categorie = :categorie AND a.nom = :nomAgence")
    List<Vehicule> findVehiculesByCategorieAndNomAgenceJPQL2(@Param("categorie") CategorieVehicule categorie,
                                                             @Param("nomAgence") String nomAgence);

    // ===== JPQL b) véhicules réservés par un client (par email) =====

    // Écriture 1 : jointures explicites (JOIN)
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.reservations r JOIN r.client c WHERE c.email = :email")
    List<Vehicule> findVehiculesReservesByEmailClientJPQL1(@Param("email") String email);

    // Écriture 2 : sans JOIN (produit cartésien + condition dans le WHERE)
    @Query("SELECT DISTINCT v FROM Vehicule v, Reservation r WHERE r.vehicule = v AND r.client.email = :email")
    List<Vehicule> findVehiculesReservesByEmailClientJPQL2(@Param("email") String email);
}