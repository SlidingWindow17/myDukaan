package shubhamgaur.dev.mydukaan.user.dto;

import shubhamgaur.dev.mydukaan.user.Role;
import shubhamgaur.dev.mydukaan.user.User;

public record UserResponse(Long id, String email, String fullName, Role role) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getEmail(), user.getFullName(), user.getRole());
    }
}