package com.exam.jee.service;

import com.exam.jee.dao.AchatsDao;
import com.exam.jee.dto.AchatsDto;
import com.exam.jee.mapper.AchatsMapper;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Stateless
public class AchatsService {

    private static final Logger log = Logger.getLogger(AchatsService.class.getName());

    @Inject
    private AchatsDao dao;

    @Inject
    private AchatsMapper mapper;

    public List<AchatsDto> findAll() {
        log.info("Recuperation de tous les achats");
        return dao.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public AchatsDto findById(Long id) {
        log.info("Recuperation de l'achat id=" + id);
        return mapper.toDto(dao.findById(id));
    }

    public void save(AchatsDto dto) {
        log.info("Sauvegarde achat : " + dto);
        dao.save(mapper.toEntity(dto));
    }

    public void delete(Long id) {
        log.info("Suppression achat id=" + id);
        dao.delete(id);
    }
}