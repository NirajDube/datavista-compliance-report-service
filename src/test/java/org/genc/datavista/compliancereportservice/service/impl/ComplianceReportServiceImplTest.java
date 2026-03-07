package org.genc.datavista.compliancereportservice.service.impl;

import java.util.Arrays;
import java.util.List;

import org.genc.datavista.compliancereportservice.dto.ReportResponseDTO;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

@ExtendWith(MockitoExtension.class)
public class ComplianceReportServiceImplTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private ComplianceReportServiceImpl complianceReportService;

    private ReportResponseDTO report1;
    private ReportResponseDTO report2;

    @BeforeEach
    void setUp() {
        report1 = ReportResponseDTO.builder().id(1L).datasetName("Data1").build();
        report2 = ReportResponseDTO.builder().id(2L).datasetName("Data2").build();
    }

    @Test
    void getAllReports_ReturnsListOfReports() {
        List<ReportResponseDTO> expectedReports = Arrays.asList(report1, report2);
        ResponseEntity<List<ReportResponseDTO>> responseEntity = new ResponseEntity<>(expectedReports, HttpStatus.OK);

        when(restTemplate.exchange(
                eq("http://governance-service/api/v1/compliance-reports"),
                eq(HttpMethod.GET),
                eq(null),
                any(ParameterizedTypeReference.class)
        )).thenReturn(responseEntity);

        List<ReportResponseDTO> actualReports = complianceReportService.getAllReports();

        assertEquals(2, actualReports.size());
        verify(restTemplate, times(1)).exchange(
                eq("http://governance-service/api/v1/compliance-reports"),
                eq(HttpMethod.GET),
                eq(null),
                any(ParameterizedTypeReference.class)
        );
    }

    @Test
    void getReportById_ReturnsReport() {
        when(restTemplate.getForObject("http://governance-service/api/v1/compliance-reports/1", ReportResponseDTO.class))
                .thenReturn(report1);

        ReportResponseDTO actualReport = complianceReportService.getReportById(1L);

        assertEquals(1L, actualReport.getId());
        assertEquals("Data1", actualReport.getDatasetName());
        verify(restTemplate, times(1)).getForObject("http://governance-service/api/v1/compliance-reports/1", ReportResponseDTO.class);
    }
}
