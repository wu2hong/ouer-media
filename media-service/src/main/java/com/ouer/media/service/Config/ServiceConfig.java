package com.ouer.media.service.Config;

import com.ouer.media.service.ServiceScanner;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackageClasses = {ServiceScanner.class})
public class ServiceConfig {
}
