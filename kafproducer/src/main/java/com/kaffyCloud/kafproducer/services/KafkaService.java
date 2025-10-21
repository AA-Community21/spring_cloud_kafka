package com.kaffyCloud.kafproducer.services;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kaffyCloud.kafproducer.utility.Constants;
import com.kaffyCloud.kafproducer.producer.IPublisher;
import com.kaffyCloud.kafproducer.topicutility.IAnotherTestingCloud;
import com.kaffyCloud.kafproducer.topicutility.IDemoTestingCloud;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class KafkaService implements IKafkaService {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(KafkaService.class);

    @Inject
    private IPublisher publisher;

    @Override
    public void publishMessage(Object message) {

        ObjectMapper mapper = new ObjectMapper();
        JsonNode jsonNode = mapper.valueToTree(message);

        JsonNode typeNode = jsonNode.get("type");
        if (typeNode == null || typeNode.isNull()) {
            logger.error("Message does not contain a 'type' field.");
            return;
        }

        String type = typeNode.asText();
        logger.info("Message type: {}", type);

        if (Constants.DEMO_TESTING_CLOUD_EVENT.equalsIgnoreCase(type)) {
            logger.info("Publishing to DEMO_TESTING_CLOUD_EVENT topic");
            publisher.publish(IDemoTestingCloud.class, message);
        } else if (Constants.ANOTHER_EVENT.equalsIgnoreCase(type)) {
            logger.info("Publishing to ANOTHER_EVENT topic");
            publisher.publish(IAnotherTestingCloud.class, message);
        } else {
            logger.error("Unknown message type: {}", type);
        }
    }
}
