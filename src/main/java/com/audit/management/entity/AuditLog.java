package com.audit.management.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Document(collection = "audit_logs")
public class AuditLog {

    @Id
    private String id;
    private String name;
    private String action;
    private String description;
    private LocalDateTime createdAt;
}
