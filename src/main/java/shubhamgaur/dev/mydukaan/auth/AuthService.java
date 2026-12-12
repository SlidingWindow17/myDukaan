package shubhamgaur.dev.mydukaan.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import shubhamgaur.dev.mydukaan.auth.dto.LoginRequest;
import shubhamgaur.dev.mydukaan.auth.dto.TokenResponse;
import shubhamgaur.dev.mydukaan.user.User;
import shubhamgaur.dev.mydukaan.user.UserService;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserService userService;
    private final TokenService tokenService;

    public TokenResponse login(LoginRequest request) {
        User user = userService.authenticate(request.email(), request.password());
        String token = tokenService.createToken(user);
        return new TokenResponse(token, "Bearer", tokenService.ttl().toSeconds());
    }
}