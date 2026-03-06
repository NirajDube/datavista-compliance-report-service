package org.genc.datavista.compliancereportservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ComplianceReportServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ComplianceReportServiceApplication.class, args);
	}

}
