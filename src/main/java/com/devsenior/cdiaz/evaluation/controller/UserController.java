package com.devsenior.cdiaz.evaluation.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.cdiaz.evaluation.model.dto.UserRequest;
import com.devsenior.cdiaz.evaluation.model.dto.UserResponse;
import com.devsenior.cdiaz.evaluation.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

// RESTFul Service -> GET -> Read, POST -> Create, PUT -> Update, DELETE -> Delete
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    private final UserService userService;

    // Crear un usuario
    @ResponseStatus(code = HttpStatus.CREATED)
    @PostMapping
    public UserResponse create(@RequestBody @Valid UserRequest user) {
        return userService.create(user);
    }

    // Obtener todos los usuarios
    @GetMapping
    public List<UserResponse> listAll() {
        return userService.getAll();
    }

    // Obtener un usuario por ID
    @GetMapping("/{code}")
    public UserResponse findByCode(@PathVariable Long code) {
        return userService.getByCode(code);
    }

    // Actualizar un usuario
    @PutMapping("/{code}")
    public UserResponse update(@PathVariable Long code, @RequestBody UserRequest user) {
        return userService.update(code, user);
    }

    // Eliminar un usuario
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    @DeleteMapping("/{code}")
    public void delete(@PathVariable Long code) {
        userService.delete(code);
    }
}
