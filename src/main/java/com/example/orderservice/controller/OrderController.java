package com.example.orderservice.controller;



import com.example.orderservice.dto.OrderCreatedEvent;
//import com.example.orderservice.config.OrderProducer;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;
import java.math.BigDecimal;
//import java.time.LocalDateTime;
import java.util.concurrent.ThreadPoolExecutor;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Resource(name="businessExecutor")
    private ThreadPoolExecutor threadPoolExecutor;

//    private final OrderProducer orderProducer;
//
//    public OrderController(OrderProducer orderProducer) {
//        this.orderProducer = orderProducer;
//    }

    @RequestMapping("/test")
    public String createOrder() {

        threadPoolExecutor.execute(()->{
            OrderCreatedEvent event = new OrderCreatedEvent(
                    "10001L",
                    "20001L",
                    new BigDecimal("199.00"),
                    "status"
            );
//            orderProducer.send(event);
        });
        return "订单创建成功";
    }

    @GetMapping("/threadPool/status")
    public Map<String, Object> threadPoolStatus() {

        Map<String, Object> status = new HashMap<>();

        status.put("poolSize", threadPoolExecutor.getPoolSize());

        status.put("activeCount", threadPoolExecutor.getActiveCount());

        status.put("corePoolSize", threadPoolExecutor.getCorePoolSize());

        status.put("maximumPoolSize", threadPoolExecutor.getMaximumPoolSize());

        status.put("queueSize", threadPoolExecutor.getQueue().size());

        status.put("completedTaskCount",
                threadPoolExecutor.getCompletedTaskCount());

        status.put("taskCount", threadPoolExecutor.getTaskCount());

        return status;
    }
}
