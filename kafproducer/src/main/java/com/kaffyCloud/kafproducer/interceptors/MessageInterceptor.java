package com.kaffyCloud.kafproducer.interceptors;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.springframework.cloud.stream.binder.ConsumerProperties;
import org.springframework.cloud.stream.binder.ProducerProperties;
import org.springframework.cloud.stream.config.BindingProperties;
import org.springframework.cloud.stream.config.BindingServiceProperties;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.support.ChannelInterceptor;

import java.util.Map;
import java.util.Optional;

import static com.kaffyCloud.kafproducer.utility.CommonUitility.*;

public class MessageInterceptor implements ChannelInterceptor {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(MessageInterceptor.class);

    @Inject
    private  BindingServiceProperties bindingServiceProperties;

    @Inject
    private ObjectMapper objectMapper;


    @Override
    public org.springframework.messaging.Message<?> preSend(org.springframework.messaging.Message<?> message, org.springframework.messaging.MessageChannel channel) {

        String payload = convertMessagePayloadToString(message.getPayload());
        Map<String, String> headers = convertMessageHeadersToString(message.getHeaders());
        logger.info("message-payload: {}", payload);
        logger.info("message-headers: {}", headers);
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

        getProducerDetails(channelNameOpt.get());
    }


    private void getProducerDetails(String binderName) throws JsonProcessingException {
        ProducerProperties producerProperties = bindingServiceProperties.getProducerProperties(binderName);
        String producerDetails = objectMapper.writeValueAsString(producerProperties);
        logger.info("Producer properties for binder {}: {}", binderName, producerDetails);
    }

    private BindingProperties getBindingProperties(String channelName) {
        return bindingServiceProperties.getBindingProperties(channelName);
    }

}
