package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl extends AbstractCrudService<Vehicule> implements IVehiculeService {
    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    @Transactional
    public VehiculeResponseDTO create(Vehicule vehicule) {
        ensureNew(vehicule.getIdVehicule(), "vehicule");
        validate(vehicule);
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {
        if (vehiculeRepository.existsByImmatriculation(dto.immatriculation())) {
            throw new IllegalArgumentException(
                    "L'immatriculation " + dto.immatriculation() + " est déjà utilisée");
        }
        Agence agence = agenceRepository.findById(dto.agenceId())
                .orElseThrow(() -> new ResourceNotFoundException("Agence", dto.agenceId()));
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        vehicule.setAgence(agence);
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findById(Long id) {
        return vehiculeMapper.toDto(findEntityById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResponseDTO> findAll() {
        return toResponseDtos(vehiculeRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResponseDTO> findByMarque(String marque) {
        return toResponseDtos(vehiculeRepository.findByMarque(marque));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResponseDTO> findByCategorieAndStatut(
            CategorieVehicule categorie, StatutVehicule statut) {
        return toResponseDtos(vehiculeRepository.findByCategorieAndStatut(categorie, statut));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResponseDTO> findByTarifJournalierBetween(BigDecimal min, BigDecimal max) {
        return toResponseDtos(
                vehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResponseDTO> findByModeleContainingIgnoreCase(String motCle) {
        return toResponseDtos(vehiculeRepository.findByModeleContainingIgnoreCase(motCle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResponseDTO> findByCategories(List<CategorieVehicule> categories) {
        return toResponseDtos(vehiculeRepository.findByCategorieIn(categories));
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByImmatriculation(String immatriculation) {
        return vehiculeRepository.existsByImmatriculation(immatriculation);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatut(StatutVehicule statut) {
        return vehiculeRepository.countByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResponseDTO> findThreeCheapest() {
        return toResponseDtos(vehiculeRepository.findTop3ByOrderByTarifJournalierAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResponseDTO> findByAgenceId(Long agenceId) {
        return toResponseDtos(vehiculeRepository.findByAgence_IdAgence(agenceId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResponseDTO> findWithoutAgence() {
        return toResponseDtos(vehiculeRepository.findByAgenceIsNull());
    }

    @Override
    @Transactional
    public VehiculeResponseDTO update(Long id, Vehicule vehicule) {
        Vehicule existing = findEntityById(id);
        validate(vehicule);
        existing.setImmatriculation(vehicule.getImmatriculation());
        existing.setMarque(vehicule.getMarque());
        existing.setModele(vehicule.getModele());
        existing.setCategorie(vehicule.getCategorie());
        existing.setTarifJournalier(vehicule.getTarifJournalier());
        existing.setStatut(vehicule.getStatut());
        existing.setAgence(vehicule.getAgence());
        existing.setEquipements(vehicule.getEquipements());
        return vehiculeMapper.toDto(vehiculeRepository.save(existing));
    }

    @Override
    public void deleteById(Long id) {
        ensureExists(vehiculeRepository, id, "Vehicule");
        vehiculeRepository.deleteById(id);
    }

    @Override
    @Transactional
    public VehiculeResponseDTO assignAgence(Long vehiculeId, Long agenceId) {
        Vehicule vehicule = findEntityById(vehiculeId);
        Agence agence = agenceRepository.findById(agenceId)
            .orElseThrow(() -> new ResourceNotFoundException("Agence", agenceId));
        vehicule.setAgence(agence);
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public VehiculeResponseDTO assignEquipment(Long idVehicule, Long idEquipment) {
        Vehicule vehicule = findEntityById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipment)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipment));
        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new ArrayList<>());
        }
        if (vehicule.getEquipements().stream()
                .noneMatch(existing -> idEquipment.equals(existing.getIdEquipement()))) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public Vehicule unassignEquipment(Long idVehicule, Long idEquipment) {
        Vehicule vehicule = findEntityById(idVehicule);
        equipementRepository.findById(idEquipment)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipment));
        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements()
                    .removeIf(equipement -> idEquipment.equals(equipement.getIdEquipement()));
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public VehiculeResponseDTO addAndAssignAgence(Vehicule vehicule, Long idAgence) {
        ensureNew(vehicule.getIdVehicule(), "vehicule");
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));
        validate(vehicule);
        vehicule.setAgence(agence);

        if (vehicule.getEquipements() != null && !vehicule.getEquipements().isEmpty()) {
            List<Equipement> resolvedEquipements = new ArrayList<>();
            for (Equipement equipement : vehicule.getEquipements()) {
                if (equipement.getIdEquipement() != null) {
                    Equipement existing = equipementRepository.findById(equipement.getIdEquipement())
                            .orElseThrow(() -> new ResourceNotFoundException(
                                    "Equipement", equipement.getIdEquipement()));
                    resolvedEquipements.add(existing);
                } else {
                    resolvedEquipements.add(equipement);
                }
            }
            vehicule.setEquipements(resolvedEquipements);
        }
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    private void validate(Vehicule vehicule) {
        if (vehicule.getTarifJournalier() != null
                && vehicule.getTarifJournalier().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le tarif journalier ne peut pas etre negatif");
        }
    }

    private Vehicule findEntityById(Long id) {
        return findById(vehiculeRepository, id, "Vehicule");
    }

    private List<VehiculeResponseDTO> toResponseDtos(List<Vehicule> vehicules) {
        return vehiculeMapper.toDtoList(vehicules);
    }
}
