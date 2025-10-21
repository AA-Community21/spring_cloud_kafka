package com.kaffyCloud.kafconsume.consumers.interfaces;

import com.kaffyCloud.kafconsume.models.IMessagePayload;
import org.springframework.messaging.Message;

public interface IAnotherConsumerService {

    void anotherConsumeMessage(Message<IMessagePayload> message);
}
