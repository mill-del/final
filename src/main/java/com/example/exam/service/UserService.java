package com.example.exam.service;


import com.example.exam.dto.UserDto;
import com.example.exam.entity.User;
import com.example.exam.mapper.UserMapper;
import com.example.exam.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor

public class UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;


    public List<UserDto> getAll() {
        return userMapper.toDtoList(userRepository.findAll());
    }

    public UserDto getById(Long id) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) return null;
        return userMapper.toDto(user);
    }

    public UserDto addUser(UserDto userDto) {
        User user = userMapper.toEntity(userDto);
        User saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }

    public UserDto updateUser(Long id, UserDto userDto) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) return null;

        User update = userMapper.toEntity(userDto);
        user.setUsername(update.getUsername());
        user.setEmail(update.getEmail());

        return userMapper.toDto(userRepository.save(user));
    }

    public Boolean deleteUser(Long id) {
        userRepository.deleteById(id);
        User user = userRepository.findById(id).orElse(null);
        return user == null;
    }
}

