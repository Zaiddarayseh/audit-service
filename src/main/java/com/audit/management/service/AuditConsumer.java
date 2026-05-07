package com.audit.management.service;

import com.audit.management.dto.AuditEvent;
import com.audit.management.entity.AuditLog;
import com.audit.management.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;



@Component
@RequiredArgsConstructor
public class AuditConsumer {
    private static int counter=0;

    private final AuditLogRepository auditLogRepository;

    @KafkaListener(topics="audit2", groupId="audit-group")
    public void consume(AuditEvent event) {

        AuditLog auditLog = new AuditLog();
        auditLog.setName(event.getName());
        auditLog.setId("" + counter++);
        auditLog.setAction(event.getAction());
        auditLog.setDescription(event.getDescription());
        auditLog.setCreatedAt(event.getCreatedAt());

        auditLogRepository.save(auditLog);
    }

}
