package org.tech.canal.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("org.tech.canal.mapper")
public class MyBatisPlusConfig {
}