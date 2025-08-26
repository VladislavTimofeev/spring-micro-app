package com.vlad.userservice.service;

import com.vlad.userservice.dto.UserDto;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserDto> findAll();
    Optional<UserDto> findById(Long id);
    UserDto save(UserDto userDto);
    Optional<UserDto> update(Long id, UserDto userDto);
    boolean delete(Long id);
}
