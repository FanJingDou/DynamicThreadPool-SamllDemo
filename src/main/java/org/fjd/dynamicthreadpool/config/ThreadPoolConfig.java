package org.fjd.dynamicthreadpool.config;

import org.fjd.dynamicthreadpool.core.CustomThreadPool;
import org.fjd.dynamicthreadpool.entity.ThreadPoolProperties;
import org.fjd.dynamicthreadpool.threadFactory.CustomThreadFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

@Configuration
public class ThreadPoolConfig {
    private static final Logger log = LoggerFactory.getLogger(ThreadPoolConfig.class);

    @Autowired
    private ThreadPoolProperties threadPoolProperties;


    @Bean
    public CustomThreadPool customThreadPool(){
        int corePoolSize = threadPoolProperties.getCorePoolSize();
        int maxPoolSize = threadPoolProperties.getMaxPoolSize();
        int keepAliveSeconds = threadPoolProperties.getKeepAliveSeconds();

        log.info("========================================");
        log.info("项目启动，新建线程池");
        log.info("当前配置值:");
        log.info("  - corePoolSize: {}", corePoolSize);
        log.info("  - maxPoolSize: {}", maxPoolSize);
        log.info("  - keepAliveSeconds: {}", keepAliveSeconds);
        log.info("========================================");

        if (corePoolSize < 0 || maxPoolSize < 1 || corePoolSize > maxPoolSize) {
            String errorMsg = String.format(
                    "线程池参数配置错误: corePoolSize=%d, maxPoolSize=%d, keepAliveSeconds=%d",
                    corePoolSize, maxPoolSize, keepAliveSeconds);
            log.error(errorMsg);
            throw new IllegalStateException(errorMsg);
        }

        CustomThreadPool customThreadPool = new CustomThreadPool(
                corePoolSize,
                maxPoolSize,
                keepAliveSeconds,
                TimeUnit.SECONDS,
                new SynchronousQueue<>(),
                new CustomThreadFactory());

        log.info("线程池 Bean 建立完成，配置已生效");
        return customThreadPool;
    }

}

