package tn.esprit.autoloc.web.controller;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.tags.Tag;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Vehicules", description = "Gestion des véhicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(
            @Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(dto));
    }

    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(
            @PathVariable CategorieVehicule categorie, @PathVariable StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarifJournalierBetween(
            @PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return vehiculeService.findByTarifJournalierBetween(min, max);
    }

    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModeleContainingIgnoreCase(@PathVariable String motCle) {
        return vehiculeService.findByModeleContainingIgnoreCase(motCle);
    }

    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable String categories) {
        List<CategorieVehicule> values = Arrays.stream(categories.split(","))
                .map(CategorieVehicule::valueOf)
                .toList();
        return vehiculeService.findByCategories(values);
    }

    @GetMapping("/recherche/immatriculation/{immatriculation}/existe")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.existsByImmatriculation(immatriculation);
    }

    @GetMapping("/recherche/statut/{statut}/nombre")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    @GetMapping("/recherche/trois-moins-chers")
    public List<VehiculeResumeDTO> findThreeCheapest() {
        return vehiculeService.findThreeCheapest();
    }

    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgenceId(@PathVariable Long agenceId) {
        return vehiculeService.findByAgenceId(agenceId);
    }

    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findWithoutAgence() {
        return vehiculeService.findWithoutAgence();
    }

    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @PutMapping("/{vehiculeId}/agence/{agenceId}")
    public Vehicule assignAgence(@PathVariable Long vehiculeId, @PathVariable Long agenceId) {
        return vehiculeService.assignAgence(vehiculeId, agenceId);
    }

    @PutMapping("/{vehiculeId}/equipement/{equipementId}")
    public Vehicule assignEquipment(
            @PathVariable Long vehiculeId, @PathVariable Long equipementId) {
        return vehiculeService.assignEquipment(vehiculeId, equipementId);
    }

    @DeleteMapping("/{vehiculeId}/equipement/{equipementId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unassignEquipment(
            @PathVariable Long vehiculeId, @PathVariable Long equipementId) {
        vehiculeService.unassignEquipment(vehiculeId, equipementId);
    }

    @PostMapping("/agence/{agenceId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule addAndAssignAgence(
            @RequestBody Vehicule vehicule, @PathVariable Long agenceId) {
        return vehiculeService.addAndAssignAgence(vehicule, agenceId);
    }
}
