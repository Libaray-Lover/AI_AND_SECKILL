package com.seckill.seckill.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** RabbitMQ 队列声明 */
@Configuration
public class RabbitConfig {
    /** 秒杀订单队列 */
    @Bean
    public Queue seckillOrderQueue() {
        return new Queue("seckill.order.queue", true); // durable
    }
}
