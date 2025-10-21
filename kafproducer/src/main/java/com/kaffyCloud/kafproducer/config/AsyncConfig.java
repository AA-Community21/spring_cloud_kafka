package com.kaffyCloud.kafproducer.config;



import com.kaffyCloud.kafproducer.producer.IPublisher;
import com.kaffyCloud.kafproducer.producer.Publisher;
import com.kaffyCloud.kafproducer.services.IKafkaService;
import com.kaffyCloud.kafproducer.services.KafkaService;
import com.kaffyCloud.kafproducer.interceptors.MessageInterceptor;
import com.kaffyCloud.kafproducer.topicutility.IAnotherTestingCloud;
import com.kaffyCloud.kafproducer.topicutility.IDemoTestingCloud;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.integration.config.GlobalChannelInterceptor;
import org.springframework.messaging.support.ChannelInterceptor;

@AutoConfiguration
public class AsyncConfig {

    @Bean
    public IPublisher getPublisher() {
        return new Publisher();
    }

    @Bean
    public IDemoTestingCloud getDemoTestingCloud() {
        return new IDemoTestingCloud() {};
    }

    @Bean
    public IAnotherTestingCloud getAnotherTestingCloud() {
        return new IAnotherTestingCloud() {};
    }

    @Bean
    public IKafkaService getKafkaService() {
        return new KafkaService();
    }

    @Bean
    @GlobalChannelInterceptor
    @ConditionalOnProperty(name = "{com.kaffyCloud.interceptors.enabled}")
    public ChannelInterceptor getChannelInterceptor() {
        return  new MessageInterceptor();
    }


}
