package com.btg.pactual.infra.messaging;

import com.btg.pactual.application.dtos.OrderCreatedEvent;
import com.btg.pactual.application.services.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import static com.btg.pactual.infra.config.RabbitMqConfig.ORDER_CREATE_QUEUE;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreatedConsumer {

    private final Logger logger = LoggerFactory.getLogger(OrderCreatedConsumer.class);
    private final OrderService orderService;

    @RabbitListener(queues = ORDER_CREATE_QUEUE)
    public void listen(Message<OrderCreatedEvent> message) {
        log.info("Message consumed: {}", message);
        orderService.save(message.getPayload());
    }
}
