package com.seckill.order.job;

import lombok.extern.slf4j.Slf4j;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.scheduling.quartz.QuartzJobBean;

/** 订单超时取消任务 — 骨架，后续 AI 工具填充具体取消+回库存逻辑 */
@Slf4j
public class OrderCancelJob extends QuartzJobBean {
    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
        // TODO: [AI填充] 扫描 status=0 且 created_at 超过15分钟的订单 → 取消 → 回 Redis 库存
        log.info("定时扫描超时未支付订单...");
    }
}
