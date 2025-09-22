package com.ouer.media.dal.config;

import com.ouer.media.dal.DalScanner;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan(basePackageClasses = {DalScanner.class})
public class DalConfig {
}
