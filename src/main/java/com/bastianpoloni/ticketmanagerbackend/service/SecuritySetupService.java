package com.bastianpoloni.ticketmanagerbackend.service;

import com.bastianpoloni.ticketmanagerbackend.model.entity.Permission;
import com.bastianpoloni.ticketmanagerbackend.model.entity.Role;
import com.bastianpoloni.ticketmanagerbackend.repository.PermissionRepository;
import com.bastianpoloni.ticketmanagerbackend.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
@Service
@RequiredArgsConstructor
public class SecuritySetupService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    /**
     * Este método se ejecuta automáticamente cuando la aplicación de Spring Boot
     * ha arrancado completamente y está lista para recibir peticiones.
     */
    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void initSecurityData() {
        log.info("Iniciando la configuración de seguridad (Roles y Permisos)...");

        // 1. Definir y crear permisos básicos
        Permission viewTickets = createPermissionIfNotFound("VIEW_TICKETS", "Ver listado de tickets");
        Permission manageTickets = createPermissionIfNotFound("MANAGE_TICKETS", "Editar y responder tickets");
        Permission deleteTickets = createPermissionIfNotFound("DELETE_TICKETS", "Eliminar tickets del sistema");
        Permission auditTickets = createPermissionIfNotFound("AUDIT_TICKETS", "Realizar auditoría con IA");

        // 2. Crear Roles y asignar permisos

        // El ADMIN tiene todos los permisos
        createRoleIfNotFound("ROLE_ADMIN", "Administrador total del sistema",
                Stream.of(viewTickets, manageTickets, deleteTickets, auditTickets).collect(Collectors.toSet()));

        // El AGENT solo puede ver y gestionar, pero no borrar ni auditar masivamente
        createRoleIfNotFound("ROLE_AGENT", "Agente de soporte",
                Stream.of(viewTickets, manageTickets).collect(Collectors.toSet()));

        log.info("Configuración de seguridad completada con éxito.");
    }

    private Permission createPermissionIfNotFound(String name, String description) {
        return permissionRepository.findByName(name).orElseGet(() -> {
            Permission permission = Permission.builder()
                    .id(UUID.randomUUID().toString())
                    .name(name)
                    .description(description)
                    .build();
            return permissionRepository.save(permission);
        });
    }

    private void createRoleIfNotFound(String name, String description, Set<Permission> permissions) {
        roleRepository.findByName(name).ifPresentOrElse(
                role -> {
                    // Si el rol existe, actualizamos sus permisos por si hubo cambios en el código
                    role.setPermissions(permissions);
                    roleRepository.save(role);
                },
                () -> {
                    Role role = Role.builder()
                            .id(UUID.randomUUID().toString())
                            .name(name)
                            .description(description)
                            .permissions(permissions)
                            .build();
                    roleRepository.save(role);
                }
        );
    }
}