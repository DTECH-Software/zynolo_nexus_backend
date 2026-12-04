package com.zynolo_nexus.fleet_service.service;

import com.zynolo_nexus.fleet_service.dto.request.AuditLogFilterRequest;
import com.zynolo_nexus.fleet_service.dto.response.AuditLogFilterResultDto;
import com.zynolo_nexus.fleet_service.enums.AuditOutcome;

public interface AuditLogService {

    void record(
            Long companyId,
            String actorUsername,
            String action,
            String entityType,
            String entityId,
            String beforeValue,
            String afterValue,
            AuditOutcome outcome,
            String reason
    );

    AuditLogFilterResultDto filterList(AuditLogFilterRequest request);
}