package org.tech.canal.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "canal")
public class CanalProperties {
    private String server = "127.0.0.1:11111";
    private String destination = "example";
}