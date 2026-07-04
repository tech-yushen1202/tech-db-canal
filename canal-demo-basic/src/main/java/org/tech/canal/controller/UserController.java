package org.tech.canal.controller;

import org.tech.canal.entity.User;
import org.tech.canal.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserMapper userMapper;

    public UserController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * 验证Canal INSERT功能：添加新用户
     * 调用此接口后，Canal监听器应能捕获INSERT事件
     */
    @PostMapping
    public User createUser(@RequestBody User user) {
        log.info("Creating user: {}", user.getName());
        userMapper.insert(user);
        log.info("User created with id: {}", user.getId());
        return user;
    }

    /**
     * 验证Canal UPDATE功能：更新用户信息
     * 调用此接口后，Canal监听器应能捕获UPDATE事件
     */
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        log.info("Updating user: {}", id);
        user.setId(id);
        userMapper.updateById(user);
        return userMapper.selectById(id);
    }

    /**
     * 验证Canal DELETE功能：删除用户
     * 调用此接口后，Canal监听器应能捕获DELETE事件
     */
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        log.info("Deleting user: {}", id);
        userMapper.deleteById(id);
    }

    /**
     * 查询所有用户（用于验证数据是否正确写入）
     */
    @GetMapping
    public List<User> getAllUsers() {
        return userMapper.selectList(null);
    }

    /**
     * 根据ID查询用户
     */
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userMapper.selectById(id);
    }
}