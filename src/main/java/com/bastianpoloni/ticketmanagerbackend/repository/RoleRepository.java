package com.bastianpoloni.ticketmanagerbackend.repository;


import com.bastianpoloni.ticketmanagerbackend.model.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {
    // Buscar un rol por su nombre para asignarlo a nuevos usuarios
    Optional<Role> findByName(String name);
}