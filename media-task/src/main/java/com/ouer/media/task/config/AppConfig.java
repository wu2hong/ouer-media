package com.ouer.media.task.config;

import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter;
import com.ouer.media.task.AppScanner;
import org.springframework.boot.autoconfigure.http.HttpMessageConverters;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

/**
 * app配置类
 *
 * @author <a href="dijun@ixiaopu.com">dijun</a>
 */
@Configuration
@EnableScheduling
@EnableWebMvc
@ComponentScan(basePackageClasses = {AppScanner.class})
public class AppConfig {

    @Bean
    public ThreadPoolTaskExecutor taskExecutor() {
        ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setCorePoolSize(5);
        taskExecutor.setKeepAliveSeconds(60 * 10);
        taskExecutor.setQueueCapacity(300);
        return taskExecutor;
    }

    @Bean
    public HttpMessageConverters fastJsonHttpMessageConverters() {
        // 1、定义convert转换消息对象
        FastJsonHttpMessageConverter fasConverter = new FastJsonHttpMessageConverter();
        // 2、添加fastJson的配置信息，比如：是否要格式化返回json数据
        FastJsonConfig fastJsonConfig = new FastJsonConfig();
        fastJsonConfig.setSerializerFeatures(SerializerFeature.PrettyFormat);
        // 3、再convert中添加配置信息
        fasConverter.setFastJsonConfig(fastJsonConfig);
        return new HttpMessageConverters(fasConverter);
    }

}
