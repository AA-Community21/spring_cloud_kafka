package com.kaffyCloud.kafproducer.parent;


import com.kaffyCloud.kafproducer.services.IKafkaService;
import jakarta.inject.Inject;
import org.springframework.cloud.stream.binder.kafka.properties.KafkaConsumerProperties;
import org.springframework.cloud.stream.binding.BindingsLifecycleController;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/kafka")
@RestController
public class KafkkkController {

    @Inject
    private ApplicationContext applicationContext;

    @Inject
    private IKafkaService kafkaService;

    @PostMapping("/publish")
    public void publishMessage(@RequestBody Object message) {

        kafkaService.publishMessage(message);
    }


    @GetMapping("/Bind")
    public void bindTest() {
        BindingsLifecycleController controller = applicationContext.getBean(BindingsLifecycleController.class);

        KafkaConsumerProperties consumerProperties = controller.defineInputBinding("DemoTestingCloud_publish");

    }
}
