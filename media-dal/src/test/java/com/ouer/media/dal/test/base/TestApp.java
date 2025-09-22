package com.ouer.media.dal.test.base;

import com.ouer.media.dal.config.DalConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Import;

@SpringBootApplication
//@SpringBootApplication(exclude = JtaAutoConfiguration.class)
@Import({DalConfig.class})
@EnableAutoConfiguration
//@EnableAutoConfiguration(exclude={DataSourceAutoConfiguration.class})
@EnableConfigurationProperties
public class TestApp {
    public static void main(String[] args) {
        try {
            SpringApplication.run(TestApp.class);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
