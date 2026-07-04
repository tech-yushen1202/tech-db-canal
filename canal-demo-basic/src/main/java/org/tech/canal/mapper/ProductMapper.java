package org.tech.canal.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.tech.canal.entity.Product;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {
}