package br.edu.ucsal.auth.dto;

import br.edu.ucsal.auth.model.UserEntity;

public class UserResponseDto {

    private Long id;
    private String name;
    private String email;
    private String role;

    public UserResponseDto(Long id, String name, String email, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public static UserResponseDto fromEntity(UserEntity user) {
        return new UserResponseDto(user.getId(), user.getName(), user.getEmail(), user.getRole());
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }
}
