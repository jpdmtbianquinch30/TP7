package com.exam.jee.mapper;

import com.exam.jee.dto.ProduitsDto;
import com.exam.jee.entities.Produits;
import org.mapstruct.Mapper;

@Mapper(componentModel = "cdi")
public interface ProduitsMapper {

    ProduitsDto toDto(Produits produits);
    Produits toEntity(ProduitsDto produitsDto);
}