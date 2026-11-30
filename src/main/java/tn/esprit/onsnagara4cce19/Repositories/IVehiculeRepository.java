package tn.esprit.onsnagara4cce19.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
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
}