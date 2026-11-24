package com.example.orderservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Component
public class ThreadPoolConfig {
    @Bean("businessExecutor")
    public ThreadPoolExecutor threadPoolExecutor(){
        System.out.printf("使用线程池");
        return new ThreadPoolExecutor(
                5,//核心线程数
                10, // 最大线程数
                60,//空闲线程存活的时间
                TimeUnit.SECONDS,//时间单位
                new LinkedBlockingDeque<>(100), //任务队列
                Executors.defaultThreadFactory(),//线程工厂
                new ThreadPoolExecutor.AbortPolicy() //拒绝策略

        );
    }
}
