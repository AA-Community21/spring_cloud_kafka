package com.kaffyCloud.kafconsume.config;

import com.kaffyCloud.kafconsume.interceptors.ConsumerInterceptor;
import com.kaffyCloud.kafconsume.consumers.implementations.AnotherConsumerService;
import com.kaffyCloud.kafconsume.consumers.implementations.ConsumerService;
import com.kaffyCloud.kafconsume.consumers.interfaces.IAnotherConsumerService;
import com.kaffyCloud.kafconsume.consumers.interfaces.IConsumerService;
import com.kaffyCloud.kafconsume.models.IMessagePayload;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.stream.binder.BinderCustomizer;
import org.springframework.cloud.stream.binder.kafka.KafkaMessageChannelBinder;
import org.springframework.context.annotation.Bean;
import org.springframework.integration.config.GlobalChannelInterceptor;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.ChannelInterceptor;

import java.util.function.Consumer;

@AutoConfiguration
public class ApplicationConfig {

    @Bean
    public IConsumerService consumerService() {
        return new ConsumerService();
    }

    @Bean
    public IAnotherConsumerService anotherConsumerService() {
        return new AnotherConsumerService();
    }

    @Bean
    public Consumer<Message<IMessagePayload>> kafkaMessageConsumer(IConsumerService consumerService) {
        return consumerService::consumeMessage;
    }


    @Bean
    public Consumer<Message<IMessagePayload>> anotherKafkaMessageConsumer(IAnotherConsumerService anotherConsumerService) {
        return anotherConsumerService::anotherConsumeMessage;
    }


    @Bean
    @GlobalChannelInterceptor
    @ConditionalOnProperty(name = {"com.kaffyCloud.interceptor.enabled"})
    public ChannelInterceptor getChannelInterceptor() {
        return new ConsumerInterceptor();
    }

    @Bean
    public BinderCustomizer binderCustomizer() {
        return (binder, binderName) -> {
            if (binder instanceof KafkaMessageChannelBinder kafkaMessageChannelBinder) {
//                kafkaMessageChannelBinder.setRebalanceListener();
            }
        };
    }
}
