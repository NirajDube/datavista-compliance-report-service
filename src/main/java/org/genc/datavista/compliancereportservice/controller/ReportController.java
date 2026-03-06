package org.genc.datavista.compliancereportservice.controller;

import org.genc.datavista.compliancereportservice.dto.ReportResponseDTO;
import org.genc.datavista.compliancereportservice.service.ComplianceReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/compliance-reports")
public class ReportController {

    private final ComplianceReportService service;

    public ReportController(ComplianceReportService service) {
        this.service = service;
    }

    @GetMapping
    public List<ReportResponseDTO> getAll() {
        return service.getAllReports();
    }

    @GetMapping("/{id}")
    public ReportResponseDTO getById(@PathVariable Long id) {
        return service.getReportById(id);
    }

    @PostMapping("/generate")
    public ResponseEntity<String> generate() {
        service.generateSnapshot();
        return ResponseEntity.ok("Snapshot trigger forwarded successfully");
    }
}