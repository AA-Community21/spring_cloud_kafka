package com.kaffyCloud.kafproducer.topicutility;



public interface IDemoTestingCloud extends ITopicPublish {

    @Override
    default String getBinding() {
        return "DemoTestingCloud_publish";
    }
}
