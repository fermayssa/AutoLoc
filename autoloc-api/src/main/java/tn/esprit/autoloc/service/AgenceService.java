package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.AgenceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.mapper.AgenceMapper;
import tn.esprit.autoloc.web.dto.AgenceDTO;

import java.util.List;

@Service
@AllArgsConstructor
public class AgenceService implements IAgenceService {

    AgenceRepository agenceRepo;
    AgenceMapper agenceMapper;

    @Override
    public List<Agence> retrieveAllAgences() {
        return (List<Agence>) agenceRepo.findAll();
    }

    @Override
    public Agence addAgence(Agence a) {
        return agenceRepo.save(a);
    }

    @Override
    public Agence updateAgence(Agence a) {
        return agenceRepo.save(a);
    }

    @Override
    public Agence retrieveAgence(Long idAgence) {
        return agenceRepo.findById(idAgence).orElse(null);
    }

    @Override
    public void removeAgence(Long idAgence) {
        agenceRepo.deleteById(idAgence);
    }

    @Override
    public List<Agence> addAgences(List<Agence> agences) {
        return (List<Agence>) agenceRepo.saveAll(agences);
    }

    @Override
    public List<Agence> getAgencesByVille(String ville) {
        return agenceRepo.findByVilleIgnoreCase(ville);
    }
    @Override
    public AgenceDTO getAgenceDto(Long idAgence) {
        Agence agence = agenceRepo.findById(idAgence)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Agence introuvable : " + idAgence));
        return agenceMapper.toDto(agence);          // conversion en 1 ligne
    }

    @Override
    public List<AgenceDTO> getAllAgencesDto() {
        return agenceMapper.toDtoList((List<Agence>) agenceRepo.findAll());
    }

    @Override
    public AgenceDTO addAgenceDto(AgenceDTO dto) {
        Agence saved = agenceRepo.save(agenceMapper.toEntity(dto));
        return agenceMapper.toDto(saved);
    }

}