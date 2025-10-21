package com.kaffyCloud.kafproducer.producer;


import com.kaffyCloud.kafproducer.topicutility.ITopicPublish;

public interface IPublisher {
    void publish(Class<? extends ITopicPublish> topicType, Object message);
}
