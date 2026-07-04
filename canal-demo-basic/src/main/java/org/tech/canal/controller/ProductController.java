package org.tech.canal.controller;

import org.tech.canal.entity.Product;
import org.tech.canal.mapper.ProductMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductMapper productMapper;

    public ProductController(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    /**
     * 验证Canal INSERT功能：添加新商品
     */
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        log.info("Creating product: {}", product.getName());
        productMapper.insert(product);
        log.info("Product created with id: {}", product.getId());
        return product;
    }

    /**
     * 验证Canal UPDATE功能：更新商品信息（如价格、库存）
     */
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        log.info("Updating product: {}", id);
        product.setId(id);
        productMapper.updateById(product);
        return productMapper.selectById(id);
    }

    /**
     * 验证Canal DELETE功能：删除商品
     */
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        log.info("Deleting product: {}", id);
        productMapper.deleteById(id);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productMapper.selectList(null);
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productMapper.selectById(id);
    }
}