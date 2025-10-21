package com.kaffyCloud.kafconsume.interceptors;

import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.springframework.cloud.stream.binder.ConsumerProperties;
import org.springframework.cloud.stream.config.BindingProperties;
import org.springframework.cloud.stream.config.BindingServiceProperties;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.support.ChannelInterceptor;

import java.util.Map;
import java.util.Optional;
import com.fasterxml.jackson.databind.ObjectMapper;

import static com.kaffyCloud.kafconsume.utility.CommonUitility.*;

public class ConsumerInterceptor implements ChannelInterceptor {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(ConsumerInterceptor.class);

    @Inject
    private BindingServiceProperties bindingServiceProperties;

    @Inject
    private ObjectMapper objectMapper;


    @Override
    public Message<?> preSend(Message<?> message, org.springframework.messaging.MessageChannel channel) {
        String payload = convertMessagePayloadToString(message.getPayload());
        Map<String, String> headers = convertMessageHeadersToString(message.getHeaders());
        logger.info("Intercepted message payload: {}", payload);
        logger.info("Intercepted message headers: {}", headers);
        try {
            channelDetailsExtractor(channel);
        } catch (JsonProcessingException e) {
            logger.warn("Failed to extract channel details: {}", e.getMessage());
        }
        return message;
    }

    private void channelDetailsExtractor(MessageChannel channel) throws JsonProcessingException {
        Optional<String> channelNameOpt = getChannelName(channel);
        BindingProperties bindingProperties = getBindingProperties(channelNameOpt.get());
        Optional<String> topicNameOpt = getTopicName(bindingProperties);

        logger.info("Channel name: {}", channelNameOpt.orElse("Unknown Channel"));
        logger.info("Topic name: {}", topicNameOpt.orElse("Unknown Topic"));

        getConsumerDetails(channelNameOpt.get());
    }

    private BindingProperties getBindingProperties(String channelName) {
        return bindingServiceProperties.getBindingProperties(channelName);
    }

    private void getConsumerDetails(String channelName) throws JsonProcessingException {

        BindingProperties bindingProperties = getBindingProperties(channelName);

        ConsumerProperties consumerProperties = bindingProperties.getConsumer();
        String group = bindingProperties.getGroup();

        logger.info("Consumer Group: {}", group);

        String consumerDetails = objectMapper.writeValueAsString(consumerProperties);
        logger.info("Consumer Properties: {}", consumerDetails);
    }

}
