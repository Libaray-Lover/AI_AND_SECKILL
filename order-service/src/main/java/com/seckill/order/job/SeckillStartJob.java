package com.seckill.order.job;

import lombok.extern.slf4j.Slf4j;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.scheduling.quartz.QuartzJobBean;

/** 商品定时上下架任务 — 骨架，后续 AI 工具填充具体上下架逻辑 */
@Slf4j
public class SeckillStartJob extends QuartzJobBean {
    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
        // TODO: [AI填充] 扫描 start_time <= now 且 status=0 → 上架(status=1)
        // TODO: [AI填充] 扫描 end_time <= now 且 status=1 → 下架(status=2)
        log.info("定时扫描商品上下架...");
    }
}
