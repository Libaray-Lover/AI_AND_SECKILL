package com.seckill.common.message;

import java.util.Map;

/** 秒杀返回码常量（所有服务共用） */
public class SecMsg {
    public static final int SUCCESS = 1;
    public static final int SOLD_OUT = -1;
    public static final int NO_STOCK = -2;
    public static final int ERR = -3;
    public static final int NOT_FOUND = -4;

    private static final Map<Integer, String> MAP = Map.of(
        SUCCESS, "秒杀成功",
        SOLD_OUT, "库存不足",
        NO_STOCK, "未初始化",
        ERR, "系统错误",
        NOT_FOUND, "商品不存在"
    );

    public static String msg(int code) {
        return MAP.getOrDefault(code, "未知错误");
    }

    private SecMsg() {}
}
