package org.genc.datavista.compliancereportservice.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ReportResponseDTO {
    private Long id;
    private String datasetName;
    private String retentionPeriod;
    private String policyStatus;
    private String complianceStatus;
    private String expiryDate;
    private Integer daysRemaining;
    private LocalDateTime createdAt;
    private String reviewComment;
}