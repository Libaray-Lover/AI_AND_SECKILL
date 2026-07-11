package com.seckill.order.consumer;

import com.seckill.common.entity.Order;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/** RabbitMQ 消费者 — 骨架，后续 AI 工具填充 MyBatis-Plus insert */
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderConsumer {

    /** 监听秒杀订单队列，异步落库 */
    @RabbitListener(queues = "seckill.order.queue")
    public void onMessage(Order order) {
        // TODO: [AI填充] orderMapper.insert(order)
        log.info("收到秒杀订单: {}", order.getOrderNo());
    }
}
