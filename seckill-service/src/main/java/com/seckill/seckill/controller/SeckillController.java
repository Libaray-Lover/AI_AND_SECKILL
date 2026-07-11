package com.seckill.seckill.controller;

import com.seckill.common.dto.Result;
import com.seckill.common.message.SecMsg;
import com.seckill.seckill.service.SeckillService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/** 秒杀接口 — 骨架，后续 AI 工具填充完整逻辑 */
@RestController
@RequestMapping("/seckill")
@RequiredArgsConstructor
public class SeckillController {

    private final SeckillService seckillService;

    /** 秒杀入口 */
    @PostMapping
    public Result<Map<String, Object>> seckill(@RequestParam Long userId,
                                               @RequestParam Long productId) {
        // TODO: [AI填充] 查商品价格 → 调用 Service → 返回
        int ret = seckillService.doSeckill(userId, productId, null);
        return Result.ok(Map.of("code", ret, "msg", SecMsg.msg(ret)));
    }

    /** 手动初始化某商品 Redis 库存 */
    @PostMapping("/init/{productId}")
    public Result<String> init(@PathVariable Long productId) {
        // TODO: [AI填充]
        return Result.ok("ok");
    }
}
