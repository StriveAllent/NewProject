//package com.example.orderservice.config;
//
//import com.example.orderservice.dto.OrderCreatedEvent;
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.kafka.annotation.KafkaListeners;
//import org.springframework.stereotype.Component;
//
//@Component
//public class OrderConsumer {
//
//    @KafkaListener(
//            topics = "order-created",
//            groupId = "order-service-group"
//    )
//    public void consume(OrderCreatedEvent event){
//        System.out.printf("收到的消费消息是："+event);
//    }
//
//}
