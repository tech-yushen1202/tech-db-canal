package org.tech.canal.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.tech.canal.entity.Order;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {
}