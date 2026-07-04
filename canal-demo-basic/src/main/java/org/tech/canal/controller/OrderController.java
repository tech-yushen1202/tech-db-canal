package org.tech.canal.controller;

import org.tech.canal.entity.Order;
import org.tech.canal.mapper.OrderMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderMapper orderMapper;

    public OrderController(OrderMapper orderMapper) {
        this.orderMapper = orderMapper;
    }

    /**
     * 验证Canal INSERT功能：创建订单
     */
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        log.info("Creating order for user: {}", order.getUserId());
        orderMapper.insert(order);
        log.info("Order created with id: {}", order.getId());
        return order;
    }

    /**
     * 验证Canal UPDATE功能：更新订单状态（如支付、发货）
     */
    @PutMapping("/{id}")
    public Order updateOrder(@PathVariable Long id, @RequestBody Order order) {
        log.info("Updating order: {}", id);
        order.setId(id);
        orderMapper.updateById(order);
        return orderMapper.selectById(id);
    }

    /**
     * 验证Canal DELETE功能：取消订单
     */
    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        log.info("Deleting order: {}", id);
        orderMapper.deleteById(id);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderMapper.selectList(null);
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderMapper.selectById(id);
    }
}