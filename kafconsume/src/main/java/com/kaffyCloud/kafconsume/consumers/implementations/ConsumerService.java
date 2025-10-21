package com.kaffyCloud.kafconsume.consumers.implementations;

import com.kaffyCloud.kafconsume.consumers.interfaces.IConsumerService;
import com.kaffyCloud.kafconsume.models.IMessagePayload;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;

public class ConsumerService implements IConsumerService {

    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(ConsumerService.class);

    @Override
    public void consumeMessage(Message<IMessagePayload> message) {
        IMessagePayload payload = message.getPayload();
        MessageHeaders springHeaders = message.getHeaders();

        logger.info("Payload: {}", payload);
        logger.info("Spring Message Headers: {}", springHeaders);

        springHeaders.forEach((key, value) -> logger.info("Header Key: {}, Header Value: {}", key, value));
    }
}
