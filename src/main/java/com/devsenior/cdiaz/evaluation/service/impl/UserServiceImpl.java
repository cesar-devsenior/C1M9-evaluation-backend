package com.devsenior.cdiaz.evaluation.service.impl;

import org.springframework.stereotype.Service;

import com.devsenior.cdiaz.evaluation.mapper.UserMapper;
import com.devsenior.cdiaz.evaluation.model.dto.UserRequest;
import com.devsenior.cdiaz.evaluation.model.dto.UserResponse;
import com.devsenior.cdiaz.evaluation.repository.UserRepository;
import com.devsenior.cdiaz.evaluation.service.UserService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public java.util.List<UserResponse> getAll() {
        return userRepository.findAll()
            .stream()
            .map(userMapper::toResponse)
            .toList();
    }

    @Override
    public UserResponse getByCode(Long code) {
        return userRepository.findByCode(code)
            .map(userMapper::toResponse)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con código: " + code));
    }

    @Override
    public UserResponse create(UserRequest userRequest) {
        var saved = userRepository.save(userMapper.toEntity(userRequest));
        return userMapper.toResponse(saved);
    }

    @Override
    public UserResponse update(Long code, UserRequest userRequest) {
        var actual = userRepository.findByCode(code)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con código: " + code));

        // Usar el mapper para actualizar la entidad existente con los datos del request
        var updatedUser = userMapper.toEntity(userRequest);
        updatedUser.setId(actual.getId());

        var saved = userRepository.save(updatedUser);
        return userMapper.toResponse(saved);
    }

    @Override
    public void delete(Long code) {
        var actual = userRepository.findByCode(code)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con código: " + code));

        userRepository.delete(actual);
    }
    
}