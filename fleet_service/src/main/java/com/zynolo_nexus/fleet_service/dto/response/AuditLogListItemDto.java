package com.zynolo_nexus.fleet_service.dto.response;

import com.zynolo_nexus.fleet_service.enums.AuditOutcome;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLogListItemDto {
    private Long id;
    private Long companyId;
    private String actorUsername;
    private String action;
    private String entityType;
    private String entityId;
    private String beforeValue;
    private String afterValue;
    private AuditOutcome outcome;
    private String reason;
    private LocalDateTime createdAt;
}