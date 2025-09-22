package com.ouer.media.task.bootstrap;

import com.ouer.media.dal.config.DalConfig;
import com.ouer.media.service.Config.ServiceConfig;
import com.ouer.media.task.config.AppConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Import;

import java.util.Arrays;
import java.util.List;

/**
 * 应用启动类
 */
@SpringBootApplication
//@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
@Import({DalConfig.class, ServiceConfig.class, AppConfig.class})
@EnableAutoConfiguration
public class App {
    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        try {
            ApplicationContext ctx = SpringApplication.run(App.class, args);

            String[] activeProfiles = ctx.getEnvironment().getActiveProfiles();
            List<String> profiles = Arrays.asList(activeProfiles);
            profiles.forEach(profile -> logger.info("media-task-app_main_profile:{}", profile));

        } catch (Exception ex) {
            ex.printStackTrace();
            logger.error("media-task-app_main_error:{}", ex.getMessage(), ex);
        }
    }
}
