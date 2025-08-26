package com.vlad.userservice.service.impl;

import com.vlad.userservice.dto.UserDto;
import com.vlad.userservice.exception.UserNotFoundException;
import com.vlad.userservice.mapper.UserMapper;
import com.vlad.userservice.model.User;
import com.vlad.userservice.repository.UserRepository;
import com.vlad.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @Override
    public List<UserDto> findAll() {
        log.info("Fetching all users");
        return userRepository.findAll().stream()
                .map(userMapper::toDto)
                .toList();
    }

    @Override
    public Optional<UserDto> findById(Long id) {
        log.info("Fetching user by id={}", id);
        return Optional.ofNullable(userRepository.findById(id)
                .map(userMapper::toDto)
                .orElseThrow(() -> new UserNotFoundException(id)));
    }

    @Override
    public UserDto save(UserDto userDto) {
        log.info("Saving new user with email={}", userDto.getEmail());
        User user = userMapper.toEntity(userDto);
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public Optional<UserDto> update(Long id, UserDto userDto) {
        log.info("Updating user with id={}", id);
        return userRepository.findById(id)
                .map(it -> {
                    it.setUsername(userDto.getUsername());
                    it.setEmail(userDto.getEmail());
                    return userMapper.toDto(userRepository.save(it));
                });
    }

    @Override
    public boolean delete(Long id) {
        log.info("Deleting user with id={}", id);
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
