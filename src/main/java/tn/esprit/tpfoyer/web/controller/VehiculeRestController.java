package tn.esprit.tpfoyer.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.domain.CategorieVehicule;
import tn.esprit.tpfoyer.domain.StatutVehicule;
import tn.esprit.tpfoyer.dto.VehiculeRequestDTO;
import tn.esprit.tpfoyer.dto.VehiculeResponseDTO;
import tn.esprit.tpfoyer.dto.VehiculeResumeDTO;
import tn.esprit.tpfoyer.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService service;

    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public VehiculeResponseDTO update(@PathVariable Long id, @Valid @RequestBody VehiculeRequestDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return service.findByMarque(marque);
    }

    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable CategorieVehicule categorie, @PathVariable StatutVehicule statut) {
        return service.findByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarifEntre(@PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return service.findByTarifEntre(min, max);
    }

    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModeleContenant(@PathVariable String motCle) {
        return service.findByModeleContenant(motCle);
    }

    @GetMapping("/recherche/top3")
    public List<VehiculeResumeDTO> findTroisMoinsChers() {
        return service.findTroisMoinsChers();
    }

    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return service.findByAgence(agenceId);
    }

    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return service.findSansAgence();
    }

    @GetMapping("/existe/{immatriculation}")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return service.existsByImmatriculation(immatriculation);
    }

    @GetMapping("/count/{statut}")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return service.countByStatut(statut);
    }

    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVille(@PathVariable String ville) {
        return service.findByVille(ville);
    }

    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return service.findByEquipement(libelle);
    }

    @GetMapping("/equipements-min/{n}")
    public List<VehiculeResumeDTO> findByEquipementsMin(@PathVariable long n) {
        return service.findByAuMoinsNEquipements(n);
    }
}