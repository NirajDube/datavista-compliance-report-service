package org.genc.datavista.compliancereportservice.controller;

import org.genc.datavista.compliancereportservice.dto.ReportResponseDTO;
import org.genc.datavista.compliancereportservice.service.ComplianceReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ReportControllerTest {

    @Mock
    private ComplianceReportService service;

    @InjectMocks
    private ReportController reportController;

    private ReportResponseDTO report1;
    private ReportResponseDTO report2;

    @BeforeEach
    void setUp() {
        report1 = ReportResponseDTO.builder().id(1L).datasetName("Data1").build();
        report2 = ReportResponseDTO.builder().id(2L).datasetName("Data2").build();
    }

    @Test
    void getAll_ReturnsListOfReports() {
        when(service.getAllReports()).thenReturn(Arrays.asList(report1, report2));

        List<ReportResponseDTO> result = reportController.getAll();

        assertEquals(2, result.size());
        verify(service, times(1)).getAllReports();
    }

    @Test
    void getById_ReturnsReport() {
        when(service.getReportById(1L)).thenReturn(report1);

        ReportResponseDTO result = reportController.getById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Data1", result.getDatasetName());
        verify(service, times(1)).getReportById(1L);
    }

}
