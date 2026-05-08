package com.bastianpoloni.ticketmanagerbackend.service;

import com.bastianpoloni.ticketmanagerbackend.model.entity.Attachment;
import com.bastianpoloni.ticketmanagerbackend.repository.AttachmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AttachmentService {

    private final AttachmentRepository attachmentRepository;

    public Attachment saveAttachmentMetadata(Attachment attachment) {
        attachment.setId(UUID.randomUUID().toString());
        return attachmentRepository.save(attachment);
    }
}