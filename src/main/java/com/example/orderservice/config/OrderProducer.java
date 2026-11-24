//package com.example.orderservice.config;
//
//import com.example.orderservice.dto.OrderCreatedEvent;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.stereotype.Component;
//
//@Component
//public class OrderProducer {
//
//    private final KafkaTemplate<String, OrderCreatedEvent> template;
//
//    public OrderProducer(KafkaTemplate<String, OrderCreatedEvent> template) {
//        this.template = template;
//    }
//
//    public void send(OrderCreatedEvent event){
//        template.send("order-created",event.orderId().toString(),event)
//                .whenComplete((result,ex)->{
//                    if (ex != null){
//                        System.err.printf("消息发送失败"+ex.getMessage());
//                        return;
//                    }
//                    System.out.printf("消息发送成功");
//
//
//        });
//    }
//}
