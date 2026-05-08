package com.bastianpoloni.ticketmanagerbackend.controller;

import com.bastianpoloni.ticketmanagerbackend.mapper.UserMapper;
import com.bastianpoloni.ticketmanagerbackend.model.dto.UserRegisterRequestDTO;
import com.bastianpoloni.ticketmanagerbackend.model.dto.UserResponseDTO;
import com.bastianpoloni.ticketmanagerbackend.model.entity.Role;
import com.bastianpoloni.ticketmanagerbackend.model.entity.User;
import com.bastianpoloni.ticketmanagerbackend.repository.RoleRepository;
import com.bastianpoloni.ticketmanagerbackend.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserMapper userMapper;
    private final RoleRepository roleRepository;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> registerAgent(@Valid @RequestBody UserRegisterRequestDTO requestDTO) {
        Role role = roleRepository.findById(requestDTO.roleId())
                .orElseThrow(() -> new RuntimeException("Role not found"));
        User user = userMapper.toEntity(requestDTO);
        user.setRole(role);
        user.setPasswordHash(requestDTO.password());
        User saved = userService.registerAgent(user);
        return ResponseEntity.ok(userMapper.toResponseDTO(saved));
    }
}

