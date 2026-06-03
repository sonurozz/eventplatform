package com.ozen.eventplatform.userservice.user.service;

import com.ozen.eventplatform.userservice.security.jwt.JwtService;
import com.ozen.eventplatform.userservice.user.domain.User;
import com.ozen.eventplatform.userservice.user.dto.LoginRequest;
import com.ozen.eventplatform.userservice.user.dto.RegisterRequest;
import com.ozen.eventplatform.userservice.user.dto.UserMeResponse;
import com.ozen.eventplatform.userservice.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public UUID register(RegisterRequest req){
        String email = req.email().trim().toLowerCase(Locale.ROOT);

        if(userRepository.existsByEmail(email)){
            throw new IllegalArgumentException("Email already exists");
        }

        String hashingPassword = passwordEncoder.encode(req.password());

        User user = User.create(req.fullname(), email, hashingPassword);
        User createdUser = userRepository.save(user);
        return createdUser.getId();
    }

    @Transactional(readOnly = true)
    public String login(LoginRequest req){
        String email = req.email().trim().toLowerCase(Locale.ROOT);

        User user = userRepository.findByEmail(email).orElseThrow(()->new IllegalArgumentException("Invalid email"));

        if(!passwordEncoder.matches(req.password(),user.getPasswordHash())){
            throw new IllegalArgumentException("Invalid credentials");
        }

        return jwtService.generateToken(user.getId().toString(), user.getEmail());
    }

    @Transactional(readOnly = true)
    public User getById(String userId) {
        UUID id = UUID.fromString(userId);
        return userRepository.findUserById(id)
                .orElseThrow(() -> new IllegalArgumentException("user not found"));
    }

    @Transactional(readOnly = true)
    public List<UserMeResponse> findAllUsers(){
        return userRepository.findAll()
                .stream()
                .map(u -> new UserMeResponse(
                        u.getId(),
                        u.getFullName(),
                        u.getEmail()
                ))
                .toList();
    }


}
