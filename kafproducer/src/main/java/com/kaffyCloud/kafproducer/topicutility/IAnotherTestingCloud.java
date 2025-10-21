package com.kaffyCloud.kafproducer.topicutility;

public interface IAnotherTestingCloud extends ITopicPublish {

    @Override
    default String getBinding() {
        return "AnotherTestingCloud_publish";
    }
}
