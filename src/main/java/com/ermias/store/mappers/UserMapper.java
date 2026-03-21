package com.ermias.store.mappers;

import com.ermias.store.dtos.UserDto;
import com.ermias.store.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper{
        UserDto toDto(User user);
    }

