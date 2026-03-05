package org.example.apiexam.service;

import lombok.RequiredArgsConstructor;
import org.example.apiexam.error.BadCredentialsException;
import org.example.apiexam.error.UserNotFoundException;
import org.example.apiexam.model.User;
import org.example.apiexam.repository.UserRepository;
import org.example.apiexam.util.JwtUtils;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;

    public String login(String username, String password) {
        // El client del professor envia "username"; en aquest projecte ho mapam a User.name.
        // També acceptam email per si l'alumne prova a loguejar-se amb email.
        User user = userRepository.findByNameIgnoreCase(username)
                .or(() -> userRepository.findByEmailIgnoreCase(username))
                .orElseThrow(() -> new UserNotFoundException(username));

        if (!BCrypt.checkpw(password, user.getPassword())) {
            throw new BadCredentialsException("Credencials incorrectes");
        }

        return jwtUtils.generateToken(user);
    }
}
