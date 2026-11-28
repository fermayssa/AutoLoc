package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientDTO;


@Mapper(componentModel = "spring")

public interface ClientMapper {
    ClientDTO toDTO(Client client);


}
