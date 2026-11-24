package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceDTO;

import java.util.List;

public interface IAgenceService {
    List<Agence> retrieveAllAgences();
    Agence addAgence(Agence a);
    Agence updateAgence(Agence a);
    Agence retrieveAgence(Long idAgence);
    void removeAgence(Long idAgence);
    List<Agence> addAgences(List<Agence> agences);
    List<Agence> getAgencesByVille(String ville);
    AgenceDTO getAgenceDto(Long idAgence);
    List<AgenceDTO> getAllAgencesDto();
    AgenceDTO addAgenceDto(AgenceDTO dto);
}