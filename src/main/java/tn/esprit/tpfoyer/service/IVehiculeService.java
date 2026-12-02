package tn.esprit.tpfoyer.service;

import tn.esprit.tpfoyer.domain.CategorieVehicule;
import tn.esprit.tpfoyer.domain.StatutVehicule;
import tn.esprit.tpfoyer.dto.VehiculeRequestDTO;
import tn.esprit.tpfoyer.dto.VehiculeResponseDTO;
import tn.esprit.tpfoyer.dto.VehiculeResumeDTO;
import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO update(Long id, VehiculeRequestDTO dto);
    void deleteById(Long id);
    VehiculeResponseDTO assignToAgence(Long idVehicule, Long idAgence);
    VehiculeResponseDTO assignToEquipement(Long idVehicule, Long idequipement);
    VehiculeResponseDTO unassignEquipement(Long idVehicule, Long idequipement);

    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContenant(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTroisMoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    List<VehiculeResumeDTO> findByVille(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findByAuMoinsNEquipements(long n);
}