package fr.esisar.bergerie.enclos;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA)
public interface EnclosMapper {

    EnclosResponseDTO toResponseDTO(Enclos enclos);
}