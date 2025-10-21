package com.kaffyCloud.kafproducer.topicutility;

public interface ITopicPublish {

    default String getBinding() {
        return null;
    }
}
