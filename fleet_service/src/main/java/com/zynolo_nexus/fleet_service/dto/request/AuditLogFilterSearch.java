package com.zynolo_nexus.fleet_service.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class AuditLogFilterSearch {
    private String actorUsername;
    private String action;
    private String entityType;
    private String entityId;
    private String outcome;
    private LocalDate dateFrom;
    private LocalDate dateTo;
}