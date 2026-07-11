package com.seckill.common.constant;

/** Redis Key 常量 */
public class RedisKeys {
    /** 秒杀库存 key 前缀：seckill:stock:{productId} */
    public static final String STOCK_PREFIX = "seckill:stock:";

    private RedisKeys() {}
}
