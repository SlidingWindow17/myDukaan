package shubhamgaur.dev.mydukaan.auth;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import shubhamgaur.dev.mydukaan.auth.dto.LoginRequest;
import shubhamgaur.dev.mydukaan.auth.dto.TokenResponse;
import shubhamgaur.dev.mydukaan.user.UserService;
import shubhamgaur.dev.mydukaan.user.dto.RegisterRequest;
import shubhamgaur.dev.mydukaan.user.dto.UserResponse;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}