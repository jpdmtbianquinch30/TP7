package com.exam.jee.service;

import com.exam.jee.dao.ProduitsDao;
import com.exam.jee.dto.ProduitsDto;
import com.exam.jee.mapper.ProduitsMapper;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;


@Stateless
public class ProduitsService {

    private static final Logger log = Logger.getLogger(ProduitsService.class.getName());

    @Inject
    private ProduitsDao dao;

    @Inject
    private ProduitsMapper mapper;

    public List<ProduitsDto> findAll() {
        log.info("Recuperation de tous les produits");
        return dao.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public ProduitsDto findById(Long id) {
        log.info("Recuperation du produit id=" + id);
        return mapper.toDto(dao.findById(id));
    }

    public void save(ProduitsDto dto) {
        log.info("Sauvegarde produit : " + dto);
        dao.save(mapper.toEntity(dto));
    }

    public void delete(Long id) {
        log.info("Suppression produit id=" + id);
        dao.delete(id);
    }
}