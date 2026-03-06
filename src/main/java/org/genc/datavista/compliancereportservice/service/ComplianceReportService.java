package org.genc.datavista.compliancereportservice.service;

import org.genc.datavista.compliancereportservice.dto.ReportResponseDTO;

import java.util.List;

public interface ComplianceReportService {
    List<ReportResponseDTO> getAllReports();

    ReportResponseDTO getReportById(Long id);

    void generateSnapshot();
}