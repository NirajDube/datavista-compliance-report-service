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
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

@ExtendWith(MockitoExtension.class)
public class ComplianceReportServiceImplTest {

    @Mock
    private RestClient.Builder restClientBuilder;
    
    @Mock
    private RestClient restClient;
    
    @Mock
    private RestClient.RequestHeadersUriSpec requestHeadersUriSpec;
    
    @Mock
    private RestClient.RequestHeadersSpec requestHeadersSpec;
    
    @Mock
    private RestClient.ResponseSpec responseSpec;

    private ComplianceReportServiceImpl complianceReportService;

    private ReportResponseDTO report1;
    private ReportResponseDTO report2;

    @BeforeEach
    void setUp() {
        when(restClientBuilder.build()).thenReturn(restClient);
        complianceReportService = new ComplianceReportServiceImpl(restClientBuilder);
        
        report1 = ReportResponseDTO.builder().id(1L).datasetName("Data1").build();
        report2 = ReportResponseDTO.builder().id(2L).datasetName("Data2").build();
    }

    @Test
    void getAllReports_ReturnsListOfReports() {
        List<ReportResponseDTO> expectedReports = Arrays.asList(report1, report2);

        when(restClient.get()).thenReturn(requestHeadersUriSpec);
        when(requestHeadersUriSpec.uri(eq("http://governance-service/api/v1/compliance-reports"))).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.body(any(ParameterizedTypeReference.class))).thenReturn(expectedReports);

        List<ReportResponseDTO> actualReports = complianceReportService.getAllReports();

        assertEquals(2, actualReports.size());
        verify(restClient, times(1)).get();
        verify(requestHeadersUriSpec, times(1)).uri("http://governance-service/api/v1/compliance-reports");
        verify(requestHeadersSpec, times(1)).retrieve();
    }

    @Test
    void getReportById_ReturnsReport() {
        when(restClient.get()).thenReturn(requestHeadersUriSpec);
        when(requestHeadersUriSpec.uri(eq("http://governance-service/api/v1/compliance-reports/1"))).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.body(ReportResponseDTO.class)).thenReturn(report1);

        ReportResponseDTO actualReport = complianceReportService.getReportById(1L);

        assertEquals(1L, actualReport.getId());
        assertEquals("Data1", actualReport.getDatasetName());
        verify(restClient, times(1)).get();
        verify(requestHeadersUriSpec, times(1)).uri("http://governance-service/api/v1/compliance-reports/1");
        verify(requestHeadersSpec, times(1)).retrieve();
    }
}
