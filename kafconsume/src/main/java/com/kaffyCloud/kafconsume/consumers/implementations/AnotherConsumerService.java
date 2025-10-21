package com.kaffyCloud.kafconsume.consumers.implementations;

import com.kaffyCloud.kafconsume.consumers.interfaces.IAnotherConsumerService;
import com.kaffyCloud.kafconsume.models.IMessagePayload;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;

public class AnotherConsumerService implements IAnotherConsumerService {

    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(AnotherConsumerService.class);

    @Override
    public void anotherConsumeMessage(Message<IMessagePayload> message) {

        IMessagePayload payload = message.getPayload();
        MessageHeaders springHeaders = message.getHeaders();

        logger.info("Payload: {}", payload);
        logger.info("Spring Message Headers: {}", springHeaders);

        springHeaders.forEach((key, value) -> logger.info("Header Key: {}, Header Value: {}", key, value));
    }
}
