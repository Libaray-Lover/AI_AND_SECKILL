package com.seckill.order.config;

import com.seckill.order.job.OrderCancelJob;
import com.seckill.order.job.SeckillStartJob;
import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Quartz 配置 — 骨架，后续 AI 工具填充 JobDetail 和 Trigger */
@Configuration
public class QuartzConfig {

    /** 订单超时取消 Job（15分钟未支付 → 取消 + 回库存） */
    @Bean
    public JobDetail orderCancelJobDetail() {
        return JobBuilder.newJob(OrderCancelJob.class)
                .withIdentity("orderCancelJob")
                .storeDurably()
                .build();
    }

    /** 商品定时上下架 Job */
    @Bean
    public JobDetail seckillStartJobDetail() {
        return JobBuilder.newJob(SeckillStartJob.class)
                .withIdentity("seckillStartJob")
                .storeDurably()
                .build();
    }
}
