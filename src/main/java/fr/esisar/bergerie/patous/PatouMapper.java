package fr.esisar.bergerie.patous;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA)
public interface PatouMapper {

    PatouResponseDTO toResponseDTO(Patou patou);
}