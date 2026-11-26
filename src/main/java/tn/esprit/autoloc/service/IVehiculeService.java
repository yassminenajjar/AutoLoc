package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;

public interface IVehiculeService {
    Vehicule create(Vehicule vehicule);
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    Vehicule update(Long id, Vehicule vehicule);
    void deleteById(Long id);
    Vehicule assignAgence(Long vehiculeId, Long agenceId);
    Vehicule assignEquipment(Long idVehicule, Long idEquipment);
    Vehicule unassignEquipment(Long idVehicule, Long idEquipment);
    Vehicule addAndAssignAgence(Vehicule vehicule, Long idAgence);

    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(
            CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifJournalierBetween(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContainingIgnoreCase(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findThreeCheapest();
    List<VehiculeResumeDTO> findByAgenceId(Long agenceId);
    List<VehiculeResumeDTO> findWithoutAgence();
}
