package com.zynolo_nexus.fleet_service.service.impl;

import com.zynolo_nexus.fleet_service.context.CompanyContext;
import com.zynolo_nexus.fleet_service.dto.request.AuditLogFilterRequest;
import com.zynolo_nexus.fleet_service.dto.request.AuditLogFilterSearch;
import com.zynolo_nexus.fleet_service.dto.response.AuditLogFilterResultDto;
import com.zynolo_nexus.fleet_service.dto.response.AuditLogListItemDto;
import com.zynolo_nexus.fleet_service.enums.AuditOutcome;
import com.zynolo_nexus.fleet_service.exception.BadRequestException;
import com.zynolo_nexus.fleet_service.model.FleetAuditLog;
import com.zynolo_nexus.fleet_service.repository.FleetAuditLogRepository;
import com.zynolo_nexus.fleet_service.service.AuditLogService;
import com.zynolo_nexus.fleet_service.exception.FleetErrorCode;
import com.zynolo_nexus.fleet_service.exception.FleetException;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuditLogServiceImpl implements AuditLogService {

    private final FleetAuditLogRepository auditLogRepository;

    @Value("${app.default.company-id:}")
    private Long defaultCompanyId;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void record(
            Long companyId,
            String actorUsername,
            String action,
            String entityType,
            String entityId,
            String beforeValue,
            String afterValue,
            AuditOutcome outcome,
            String reason
    ) {
        Long resolvedCompanyId = companyId != null ? companyId : CompanyContext.getCompanyId();
        if (resolvedCompanyId == null) {
            log.warn("Skipping audit log because companyId is null for action={}", action);
            return;
        }

        try {
            FleetAuditLog entry = new FleetAuditLog();
            entry.setCompanyId(resolvedCompanyId);
            entry.setActorUsername(hasText(actorUsername) ? actorUsername.trim() : "system");
            entry.setAction(hasText(action) ? action.trim() : "UNKNOWN_ACTION");
            entry.setEntityType(hasText(entityType) ? entityType.trim() : "UNKNOWN");
            entry.setEntityId(trimToNull(entityId));
            entry.setBeforeValue(beforeValue);
            entry.setAfterValue(afterValue);
            entry.setOutcome(outcome != null ? outcome : AuditOutcome.SUCCESS);
            entry.setReason(trimToNull(reason));
            entry.setCreatedAt(LocalDateTime.now());
            auditLogRepository.save(entry);
        } catch (Exception ex) {
            log.warn("Failed to write fleet audit log for action={}: {}", action, ex.getMessage());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public AuditLogFilterResultDto filterList(AuditLogFilterRequest request) {
        Long companyId = requireCompanyId();
        Pageable pageable = PageRequest.of(
                request.getPage(),
                request.getSize(),
                Sort.by(resolveDirection(request.getSortDirection()), resolveSortColumn(request.getSortColumn()))
        );

        Page<FleetAuditLog> page = auditLogRepository.findAll(
                buildSpecification(companyId, request.getSearch()),
                pageable
        );

        List<AuditLogListItemDto> content = page.getContent().stream()
                .map(this::toDto)
                .toList();

        return AuditLogFilterResultDto.builder()
                .content(content)
                .size(content.size())
                .totalRecords(page.getTotalElements())
                .build();
    }

    private Specification<FleetAuditLog> buildSpecification(Long companyId, AuditLogFilterSearch search) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.equal(root.get("companyId"), companyId));

            if (search != null) {
                if (hasText(search.getActorUsername())) {
                    predicates.add(cb.like(
                            cb.lower(root.get("actorUsername")),
                            like(search.getActorUsername())
                    ));
                }
                if (hasText(search.getAction())) {
                    predicates.add(cb.equal(
                            cb.upper(root.get("action")),
                            search.getAction().trim().toUpperCase(Locale.ROOT)
                    ));
                }
                if (hasText(search.getEntityType())) {
                    predicates.add(cb.equal(
                            cb.upper(root.get("entityType")),
                            search.getEntityType().trim().toUpperCase(Locale.ROOT)
                    ));
                }
                if (hasText(search.getEntityId())) {
                    predicates.add(cb.equal(root.get("entityId"), search.getEntityId().trim()));
                }
                if (hasText(search.getOutcome())) {
                    predicates.add(cb.equal(
                            root.get("outcome"),
                            AuditOutcome.valueOf(search.getOutcome().trim().toUpperCase(Locale.ROOT))
                    ));
                }
                if (search.getDateFrom() != null) {
                    predicates.add(cb.greaterThanOrEqualTo(
                            root.get("createdAt"),
                            search.getDateFrom().atStartOfDay()
                    ));
                }
                if (search.getDateTo() != null) {
                    predicates.add(cb.lessThanOrEqualTo(
                            root.get("createdAt"),
                            search.getDateTo().atTime(LocalTime.MAX)
                    ));
                }
            }

            return cb.and(predicates.toArray(Predicate[]::new));
        };
    }

    private AuditLogListItemDto toDto(FleetAuditLog logEntry) {
        return AuditLogListItemDto.builder()
                .id(logEntry.getId())
                .companyId(logEntry.getCompanyId())
                .actorUsername(logEntry.getActorUsername())
                .action(logEntry.getAction())
                .entityType(logEntry.getEntityType())
                .entityId(logEntry.getEntityId())
                .beforeValue(logEntry.getBeforeValue())
                .afterValue(logEntry.getAfterValue())
                .outcome(logEntry.getOutcome())
                .reason(logEntry.getReason())
                .createdAt(logEntry.getCreatedAt())
                .build();
    }

    private Long requireCompanyId() {
        Long companyId = CompanyContext.getCompanyId();
        if (companyId == null) {
            companyId = defaultCompanyId;
        }
        if (companyId == null) {
//            throw new BadRequestException("Company context is required");
            throw new FleetException(
                    FleetErrorCode.MISSING_COMPANY_CONTEXT
            );
        }
        return companyId;
    }

    private String resolveSortColumn(String sortColumn) {
        if (!hasText(sortColumn)) {
            return "createdAt";
        }
        return switch (sortColumn) {
            case "createdAt", "action", "entityType", "actorUsername", "outcome" -> sortColumn;
            default -> "createdAt";
        };
    }

    private Sort.Direction resolveDirection(String direction) {
        return "ASC".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
    }

    private String trimToNull(String value) {
        return hasText(value) ? value.trim() : null;
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private String like(String value) {
        return "%" + value.trim().toLowerCase(Locale.ROOT) + "%";
    }
}