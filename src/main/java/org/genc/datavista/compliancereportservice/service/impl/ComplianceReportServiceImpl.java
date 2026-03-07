package org.genc.datavista.compliancereportservice.service.impl;

import org.genc.datavista.compliancereportservice.dto.ReportResponseDTO;
import org.genc.datavista.compliancereportservice.service.ComplianceReportService;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class ComplianceReportServiceImpl implements ComplianceReportService {

    private final RestClient restClient;

    public ComplianceReportServiceImpl(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.build();
    }

    @Override
    public List<ReportResponseDTO> getAllReports() {
        String url = "http://governance-service/api/v1/compliance-reports";

        return restClient.get()
                .uri(url)
                .retrieve()
                .body(new ParameterizedTypeReference<List<ReportResponseDTO>>() {});
    }

    @Override
    public ReportResponseDTO getReportById(Long id) {
        String url = "http://governance-service/api/v1/compliance-reports/" + id;
        
        return restClient.get()
                .uri(url)
                .retrieve()
                .body(ReportResponseDTO.class);
    }

    @Override
    public void generateSnapshot() {
        String url = "http://governance-service/api/v1/compliance-reports/generate";
        
        restClient.post()
                .uri(url)
                .retrieve()
                .toBodilessEntity();
    }
}