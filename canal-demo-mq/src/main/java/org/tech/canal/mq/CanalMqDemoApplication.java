package org.tech.canal.mq;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Canal MQ Demo项目启动类
 *
 * 本模块演示通过消息中间件(RabbitMQ)方式监听Canal的binlog事件
 *
 * 架构说明：
 * ┌──────────┐    binlog    ┌────────────┐    MQ消息    ┌──────────────┐
 * │  MySQL   │ ────────────> │ Canal Server│ ───────────> │   RabbitMQ   │
 * └──────────┘              └────────────┘              └───────┬──────┘
 *                                                              │
 *                                                              v
 *                                                      ┌──────────────┐
 *                                                      │ 本应用       │
 *                                                      │ @RabbitListener│
 *                                                      └──────────────┘
 *
 * 使用方式：
 * 1. 启动RabbitMQ (docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:management)
 * 2. 配置Canal Server推送到RabbitMQ（参考 resources/canal-config/ 目录下的配置示例）
 * 3. 运行此启动类
 * 4. 通过API操作数据库，观察控制台日志中MQ消费者的输出
 *
 * 与canal-demo-basic的区别：
 * - basic模块：直接使用CanalConnector连接Canal Server拉取数据
 * - mq模块：通过RabbitMQ消费Canal Server推送的消息，实现解耦
 */
@SpringBootApplication
public class CanalMqDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CanalMqDemoApplication.class, args);
        System.out.println("========================================");
        System.out.println("  Canal MQ Demo Application Started");
        System.out.println("  -------------------------------");
        System.out.println("  监听模式: RabbitMQ消息队列");
        System.out.println("  监听队列: example_db");
        System.out.println("  -------------------------------");
        System.out.println("  控制台将显示从RabbitMQ收到的Canal事件");
        System.out.println("========================================");
    }
}