package org.genc.datavista.compliancereportservice.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {

    /**
     * By adding @LoadBalanced, this RestTemplate bean is enhanced with
     * client-side load balancing capabilities. When you use a URL like
     * "http://governance-service/...", it will automatically resolve
     * the service name using Eureka Service Discovery.
     */
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}