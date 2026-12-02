package tn.esprit.tpfoyer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.tpfoyer.domain.CategorieVehicule;
import tn.esprit.tpfoyer.domain.StatutVehicule;
import tn.esprit.tpfoyer.domain.Vehicule;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<Vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(BigDecimal min, BigDecimal max);
    List<Vehicule> findByModeleContainingIgnoreCase(String motCle);
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<Vehicule> findTop3ByOrderByTarifJournalierAsc();
    List<Vehicule> findByAgence_IdAgence(Long agenceId);
    List<Vehicule> findByAgenceIsNull();

    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.ville = :ville")
    List<Vehicule> findByVilleAgence(@Param("ville") String ville);

    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.equipements e WHERE e.libelle = :libelle")
    List<Vehicule> findByEquipement(@Param("libelle") String libelle);

    @Query("""
        SELECT v FROM Vehicule v JOIN v.equipements e
        GROUP BY v
        HAVING COUNT(e) >= :n
        """)
    List<Vehicule> findAvecAuMoinsNEquipements(@Param("n") long n);

    @Query("SELECT v FROM Vehicule v LEFT JOIN FETCH v.agence LEFT JOIN FETCH v.equipements WHERE v.id = :id")
    Optional<Vehicule> findByIdAvecEquipements(@Param("id") Long id);
}