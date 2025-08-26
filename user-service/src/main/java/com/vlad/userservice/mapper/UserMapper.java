package com.vlad.userservice.mapper;

import com.vlad.userservice.dto.UserDto;
import com.vlad.userservice.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(UserDto userDto);
}
