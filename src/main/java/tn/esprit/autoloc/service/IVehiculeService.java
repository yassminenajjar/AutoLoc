package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;

public interface IVehiculeService {
    VehiculeResponseDTO create(Vehicule vehicule);
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResponseDTO> findAll();
    VehiculeResponseDTO update(Long id, Vehicule vehicule);
    void deleteById(Long id);
    VehiculeResponseDTO assignAgence(Long vehiculeId, Long agenceId);
    VehiculeResponseDTO assignEquipment(Long idVehicule, Long idEquipment);
    Vehicule unassignEquipment(Long idVehicule, Long idEquipment);
    VehiculeResponseDTO addAndAssignAgence(Vehicule vehicule, Long idAgence);

    List<VehiculeResponseDTO> findByMarque(String marque);
    List<VehiculeResponseDTO> findByCategorieAndStatut(
            CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResponseDTO> findByTarifJournalierBetween(BigDecimal min, BigDecimal max);
    List<VehiculeResponseDTO> findByModeleContainingIgnoreCase(String motCle);
    List<VehiculeResponseDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResponseDTO> findThreeCheapest();
    List<VehiculeResponseDTO> findByAgenceId(Long agenceId);
    List<VehiculeResponseDTO> findWithoutAgence();
}
