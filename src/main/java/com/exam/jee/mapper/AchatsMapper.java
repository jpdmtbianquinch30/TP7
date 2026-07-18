package com.exam.jee.mapper;

import com.exam.jee.dto.AchatsDto;
import com.exam.jee.entities.Achats;
import org.mapstruct.Mapper;

@Mapper(componentModel = "cdi")
public interface AchatsMapper {

    AchatsDto toDto(Achats achats);
    Achats toEntity(AchatsDto achatsDto);
}