package org.fjd.dynamicthreadpool.core;

import org.fjd.dynamicthreadpool.threadFactory.CustomThreadFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.*;

public class CustomThreadPool extends ThreadPoolExecutor {

    private static final Logger log = LoggerFactory.getLogger(CustomThreadPool.class);

    public CustomThreadPool(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, CustomThreadFactory threadFactory) {
        super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory);
        log.info("┌─────────────────────────────────────────┐");
        log.info("│   【线程池实例创建/更新】              │");
        log.info("├─────────────────────────────────────────┤");
        log.info("│ 核心线程数: {}", corePoolSize);
        log.info("│ 最大线程数: {}", maximumPoolSize);
        log.info("│ 空闲时间:   {} 秒", keepAliveTime);
        log.info("└─────────────────────────────────────────┘");
    }


    //设置线程池核心线程数
    public void setCorePoolSize(int corePoolSize){
        if(corePoolSize < 0 || corePoolSize > getMaximumPoolSize()){
            String errorMsg = String.format("核心线程数设置不合理: corePoolSize=%d, maxPoolSize=%d", corePoolSize, getMaximumPoolSize());
            log.error(errorMsg);
            throw new IllegalArgumentException(errorMsg);
        }
        super.setCorePoolSize(corePoolSize);
        log.info("【运行时调整】核心线程数 → {}", corePoolSize);
    }

    //设置线程池最大线程数
    public void setMaximumPoolSize(int maximumPoolSize){
        if(maximumPoolSize < 1 || getCorePoolSize() > maximumPoolSize ){
            String errorMsg = String.format("最大线程数设置不合理: corePoolSize=%d, maxPoolSize=%d", getCorePoolSize(), maximumPoolSize);
            log.error(errorMsg);
            throw new IllegalArgumentException(errorMsg);
        }
        super.setMaximumPoolSize(maximumPoolSize);
        log.info("【运行时调整】最大线程数 → {}", maximumPoolSize);
    }

    //设置空闲时间
    public void setKeepAliveTime(long time, TimeUnit unit) {
        super.setKeepAliveTime(time, unit);
        log.info("【运行时调整】空闲时间 → {} {}", time, unit);
    }

    //设置队列

    //设置队列容量

}

