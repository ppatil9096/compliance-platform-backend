package com.india.sme.compliance.config;

import com.india.sme.compliance.documents.service.StorageProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

@Configuration
@EnableScheduling
@EnableConfigurationProperties({StorageProperties.class})
public class AppConfig {
}
