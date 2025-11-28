package com.sky.task;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * 订单状态定时任务
 */
@Component//创建定时任务类
@Slf4j
public class Task {
    /**
     * 定时任务
     */
//    @Scheduled(cron = "0/5 * * * * ?")
    public void executeTask(){
        log.info("开始执行定时任务:{}",new Date());
    }
}
