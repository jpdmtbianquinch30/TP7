package com.exam.jee.service;


import com.exam.jee.dao.UsersDao;
import com.exam.jee.dto.UsersDto;
import com.exam.jee.mapper.UsersMapper;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Stateless
public class UsersService {

    private static final Logger log = Logger.getLogger(UsersService.class.getName());

    @Inject
    private UsersDao dao;

    @Inject
    private UsersMapper mapper;

    public List<UsersDto> findAll() {
        log.info("Recuperation de tous les users");
        return dao.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public UsersDto findById(Long id) {
        log.info("Recuperation du user id=" + id);
        return mapper.toDto(dao.findById(id));
    }

    public void save(UsersDto dto) {
        log.info("Sauvegarde user : " + dto);
        dao.save(mapper.toEntity(dto));
    }

    public void delete(Long id) {
        log.info("Suppression user id=" + id);
        dao.delete(id);
    }
}