package com.bastianpoloni.ticketmanagerbackend.repository;

import com.bastianpoloni.ticketmanagerbackend.model.entity.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AttachmentRepository extends JpaRepository<Attachment, String> {

    // Buscar todos los archivos adjuntos de un ticket específico
    List<Attachment> findByTicketId(String ticketId);
}