package com.zynolo_nexus.fleet_service.controller;

import com.zynolo_nexus.fleet_service.dto.api.MessageResponseDTO;
import com.zynolo_nexus.fleet_service.dto.request.AuditLogFilterRequest;
import com.zynolo_nexus.fleet_service.dto.response.AuditLogFilterResultDto;
import com.zynolo_nexus.fleet_service.service.AuditLogService;
import com.zynolo_nexus.fleet_service.service.support.ResponseMessageHelper;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/fleet/audit-log")
@Tag(name = "FLAL - Audit Log", description = "Read-only fleet activity & security audit log")
public class AuditLogController {

    private final AuditLogService auditLogService;
    private final ResponseMessageHelper messages;

    @PostMapping("/filter-list")
    public MessageResponseDTO<AuditLogFilterResultDto> filterList(
            @Valid @RequestBody AuditLogFilterRequest request
    ) {
        return MessageResponseDTO.<AuditLogFilterResultDto>builder()
                .success(true)
                .message(messages.get("fleet.audit.log.filter.success"))
                .data(auditLogService.filterList(request))
                .errors(null)
                .errorCode("0")
                .responseTime(LocalDateTime.now())
                .build();
    }
}