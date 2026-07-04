package org.tech.canal.mq.listener;

import org.tech.canal.mq.dto.FlatMessage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
public class CanalMqListener {

    private final ObjectMapper objectMapper;

    public CanalMqListener(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * 验证Canal通过RabbitMQ推送的INSERT事件
     * Canal Server配置canal.mq.flatMessage=true后，推送的JSON格式为FlatMessage
     * 消费此队列即可监听数据库的INSERT操作
     */
    @RabbitListener(queues = "${canal.mq.queue}")
    public void onMessage(String message) {
        try {
            FlatMessage flatMessage = objectMapper.readValue(message, FlatMessage.class);
            
            log.info("========== Canal MQ Event ==========");
            log.info("Message ID: {}", flatMessage.getId());
            log.info("Database: {}", flatMessage.getDatabase());
            log.info("Table: {}", flatMessage.getTable());
            log.info("Event Type: {}", flatMessage.getType());
            log.info("Execute Time: {}", flatMessage.getEs());
            
            switch (flatMessage.getType()) {
                case "INSERT":
                    log.info("INSERT Data: {}", flatMessage.getData());
                    break;
                case "UPDATE":
                    log.info("UPDATE - Before: {}", flatMessage.getOld());
                    log.info("UPDATE - After: {}", flatMessage.getData());
                    break;
                case "DELETE":
                    log.info("DELETE Data: {}", flatMessage.getOld());
                    break;
                default:
                    log.info("Other Event Type: {}", flatMessage.getType());
            }
            
            log.info("======================================");
            
        } catch (JsonProcessingException e) {
            log.error("Failed to parse Canal MQ message", e);
            log.error("Raw message: {}", message);
        }
    }
}