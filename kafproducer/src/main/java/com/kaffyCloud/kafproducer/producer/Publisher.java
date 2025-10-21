package com.kaffyCloud.kafproducer.producer;


import com.kaffyCloud.kafproducer.models.IMessagePayload;
import com.kaffyCloud.kafproducer.models.MessagePayload;
import com.kaffyCloud.kafproducer.topicutility.ITopicPublish;
import jakarta.inject.Inject;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.context.ApplicationContext;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.GenericMessage;
import org.springframework.messaging.support.MessageHeaderAccessor;

import java.util.HashMap;
import java.util.Map;

public class Publisher implements IPublisher {

    @Inject
    private ApplicationContext applicationContext;

    @Inject
    private StreamBridge streamBridge;


    @Override
    public void publish(Class<? extends ITopicPublish> topicType, Object message) {
        ITopicPublish topicPublish = applicationContext.getBean(topicType);

        String binding = topicPublish.getBinding();

        IMessagePayload messagePayload = new MessagePayload();
        messagePayload.setPayload(message);

        Map<String, Object> headers = new HashMap<>();
        headers.put("source", "kafka-service");
        headers.put("messageId", java.util.UUID.randomUUID().toString());

        Message<IMessagePayload> springMessage = buildMessage(messagePayload, headers);

        streamBridge.send(binding, springMessage);
    }

    private <T> Message<T> buildMessage(T payload, Map<String, Object> headers) {
        MessageHeaderAccessor accessor = new MessageHeaderAccessor();
        headers.forEach(accessor::setHeader);
        return new GenericMessage<>(payload, accessor.getMessageHeaders());
    }
}
