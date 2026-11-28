package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AgenceMapper {          // ← interface, pas class

    // Entité -> DTO (renommage nom -> nomAgence)
    @Mapping(target = "nomAgence", source = "nom")
    AgenceDTO toDto(Agence agence);

    // Liste d'entités -> liste de DTO (MapStruct réutilise toDto)
    List<AgenceDTO> toDtoList(List<Agence> agences);

    // DTO -> Entité (sens inverse, pour le POST)
    @Mapping(target = "nom", source = "nomAgence")
    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "employes", ignore = true)
    Agence toEntity(AgenceDTO dto);
}