package org.genc.datavista.compliancereportservice.service.impl;

import org.genc.datavista.compliancereportservice.dto.ReportResponseDTO;
import org.genc.datavista.compliancereportservice.service.ComplianceReportService;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ComplianceReportServiceImpl implements ComplianceReportService {

    private final RestTemplate restTemplate;

    public ComplianceReportServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public List<ReportResponseDTO> getAllReports() {
        // Eureka translates "governance-service" to the real IP/Port
        String url = "http://governance-service/api/v1/compliance-reports";

        return restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<ReportResponseDTO>>() {}
        ).getBody();
    }

    @Override
    public ReportResponseDTO getReportById(Long id) {
        String url = "http://governance-service/api/v1/compliance-reports/" + id;
        return restTemplate.getForObject(url, ReportResponseDTO.class);
    }

    @Override
    public void generateSnapshot() {
        String url = "http://governance-service/api/v1/compliance-reports/generate";
        restTemplate.postForObject(url, null, String.class);
    }
}