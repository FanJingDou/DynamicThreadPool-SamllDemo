package org.fjd.dynamicthreadpool.entity;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

/**
 * @Program: DynamicThreadPool
 * @ClassName: ThreadPoolProperties
 * @Author: FanJD
 * @Date: 2026-04-19 21:44:49
 * @JDKVersion: 21
 * @Version 1.0
 * @Description
 */
@Component
@ConfigurationProperties(prefix = "threadpool")
public class ThreadPoolProperties {
    private int corePoolSize = 1;
    private int maxPoolSize = 1;
    //private int queueCapacity;
    private int keepAliveSeconds = 5;


    public int getCorePoolSize() {
        return corePoolSize;
    }

    public void setCorePoolSize(int corePoolSize) {
        this.corePoolSize = corePoolSize;
    }

    public int getMaxPoolSize() {
        return maxPoolSize;
    }

    public void setMaxPoolSize(int maxPoolSize) {
        this.maxPoolSize = maxPoolSize;
    }

//    public int getQueueCapacity() {
//        return queueCapacity;
//    }
//
//    public void setQueueCapacity(int queueCapacity) {
//        this.queueCapacity = queueCapacity;
//    }

    public int getKeepAliveSeconds() {
        return keepAliveSeconds;
    }

    public void setKeepAliveSeconds(int keepAliveSeconds) {
        this.keepAliveSeconds = keepAliveSeconds;
    }
}
