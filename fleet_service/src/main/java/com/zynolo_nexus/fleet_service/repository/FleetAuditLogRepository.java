package com.zynolo_nexus.fleet_service.repository;

import com.zynolo_nexus.fleet_service.model.FleetAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FleetAuditLogRepository
        extends JpaRepository<FleetAuditLog, Long>, JpaSpecificationExecutor<FleetAuditLog> {
}