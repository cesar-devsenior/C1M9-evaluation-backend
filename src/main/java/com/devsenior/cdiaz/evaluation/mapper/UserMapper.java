package com.devsenior.cdiaz.evaluation.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.devsenior.cdiaz.evaluation.model.dto.UserRequest;
import com.devsenior.cdiaz.evaluation.model.dto.UserResponse;
import com.devsenior.cdiaz.evaluation.model.entity.Role;
import com.devsenior.cdiaz.evaluation.model.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

    /**
     * Convierte un UserRequest a una entidad User
     * @param userRequest DTO de entrada
     * @return Entidad User
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", source = "role", qualifiedByName = "stringToRole")
    User toEntity(UserRequest userRequest);

    /**
     * Convierte una entidad User a UserResponse
     * @param user Entidad User
     * @return DTO de respuesta
     */
    @Mapping(target = "role", source = "role", qualifiedByName = "roleToString")
    UserResponse toResponse(User user);

    /**
     * Convierte un String a Role enum
     * @param role String del rol
     * @return Role enum
     */
    @Named("stringToRole")
    default Role stringToRole(String role) {
        if (role == null) {
            return null;
        }
        try {
            return Role.valueOf(role.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Rol inválido: " + role);
        }
    }

    /**
     * Convierte un Role enum a String
     * @param role Role enum
     * @return String del rol
     */
    @Named("roleToString")
    default String roleToString(Role role) {
        return role != null ? role.name() : null;
    }
}
