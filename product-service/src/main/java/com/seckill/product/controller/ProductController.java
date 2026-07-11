package com.seckill.product.controller;

import com.seckill.common.dto.Result;
import com.seckill.common.entity.Product;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** 商品列表接口 — 骨架，后续 AI 工具填充 Redis 库存覆盖逻辑 */
@RestController
@RequestMapping("/product")
public class ProductController {

    @GetMapping("/list")
    public Result<List<Product>> list() {
        // TODO: [AI填充] 查 MySQL 商品表 → Redis 覆盖实时库存 → 返回
        return Result.ok(List.of());
    }

    @GetMapping("/{id}")
    public Result<Product> detail(@PathVariable Long id) {
        // TODO: [AI填充] 单商品详情
        return Result.ok(null);
    }
}
