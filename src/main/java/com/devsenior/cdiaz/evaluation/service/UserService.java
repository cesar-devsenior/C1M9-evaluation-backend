package com.devsenior.cdiaz.evaluation.service;

import java.util.List;

import com.devsenior.cdiaz.evaluation.model.dto.UserRequest;
import com.devsenior.cdiaz.evaluation.model.dto.UserResponse;

public interface UserService {
    List<UserResponse> getAll();

    UserResponse getByCode(Long code);

    UserResponse create(UserRequest user);

    UserResponse update(Long code, UserRequest user);

    void delete(Long code);
}
