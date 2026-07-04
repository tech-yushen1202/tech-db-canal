package org.tech.canal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Canal Demo项目启动类
 * 
 * Canal是阿里巴巴旗下的一款开源数据库增量日志订阅与消费组件，
 * 基于MySQL的binlog日志实现数据同步。
 * 
 * 本项目演示Canal的核心功能：
 * 1. INSERT事件监听 - 监听数据库插入操作
 * 2. UPDATE事件监听 - 监听数据库更新操作  
 * 3. DELETE事件监听 - 监听数据库删除操作
 * 
 * 使用方式：
 * 1. 确保MySQL已配置binlog（需开启ROW模式）
 * 2. 安装并启动Canal Server（默认端口11111）
 * 3. 创建Canal实例（默认实例名：example）
 * 4. 运行此启动类
 * 5. 通过REST API操作数据库，观察控制台日志中Canal监听器的输出
 * 
 * 测试API：
 * - POST   /api/users      创建用户（验证INSERT事件）
 * - PUT    /api/users/{id} 更新用户（验证UPDATE事件）
 * - DELETE /api/users/{id} 删除用户（验证DELETE事件）
 * - GET    /api/users      查询所有用户
 * 
 * 同理可测试 /api/products 和 /api/orders 接口
 */
@SpringBootApplication
@EnableConfigurationProperties
public class CanalDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CanalDemoApplication.class, args);
        System.out.println("========================================");
        System.out.println("  Canal Demo Application Started");
        System.out.println("  -------------------------------");
        System.out.println("  API Endpoints:");
        System.out.println("    GET    /api/users      - 查询所有用户");
        System.out.println("    POST   /api/users      - 创建用户(验证INSERT)");
        System.out.println("    PUT    /api/users/{id} - 更新用户(验证UPDATE)");
        System.out.println("    DELETE /api/users/{id} - 删除用户(验证DELETE)");
        System.out.println("    GET    /api/products   - 查询所有商品");
        System.out.println("    POST   /api/products   - 创建商品(验证INSERT)");
        System.out.println("    PUT    /api/products/{id} - 更新商品(验证UPDATE)");
        System.out.println("    DELETE /api/products/{id} - 删除商品(验证DELETE)");
        System.out.println("    GET    /api/orders     - 查询所有订单");
        System.out.println("    POST   /api/orders     - 创建订单(验证INSERT)");
        System.out.println("    PUT    /api/orders/{id} - 更新订单(验证UPDATE)");
        System.out.println("    DELETE /api/orders/{id} - 删除订单(验证DELETE)");
        System.out.println("  -------------------------------");
        System.out.println("  控制台将显示Canal监听到的数据库变更事件");
        System.out.println("========================================");
    }
}