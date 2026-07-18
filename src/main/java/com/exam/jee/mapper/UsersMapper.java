package com.exam.jee.mapper;

import com.exam.jee.dto.UsersDto;
import com.exam.jee.entities.Users;
import org.mapstruct.Mapper;

@Mapper(componentModel = "cdi")
public interface UsersMapper {

    UsersDto toDto(Users users);
    Users toEntity(UsersDto usersDto);
}