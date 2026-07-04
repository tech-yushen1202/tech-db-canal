package org.tech.canal.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.tech.canal.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}