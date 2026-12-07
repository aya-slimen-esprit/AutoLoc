
package tn.esprit.autoloc.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import tn.esprit.autoloc.autoloc.domain.Client;
import tn.esprit.autoloc.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.autoloc.dto.ClientResponseDto;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "contrats", ignore = true)
    Client toEntity(ClientRequestDto dto);

    ClientResponseDto toDto(Client client);
}