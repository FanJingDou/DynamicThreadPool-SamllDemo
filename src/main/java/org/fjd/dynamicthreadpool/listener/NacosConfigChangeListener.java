package org.fjd.dynamicthreadpool.listener;

import org.fjd.dynamicthreadpool.core.CustomThreadPool;
import org.fjd.dynamicthreadpool.entity.ThreadPoolProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.scope.refresh.RefreshScopeRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class NacosConfigChangeListener {

    private static final Logger log = LoggerFactory.getLogger(NacosConfigChangeListener.class);

    @Autowired
    private ThreadPoolProperties threadPoolProperties;

    @Autowired
    private CustomThreadPool customThreadPool;

    @EventListener
    public void onRefreshEvent(RefreshScopeRefreshedEvent event) {

        int corePoolSize = threadPoolProperties.getCorePoolSize();
        int maxPoolSize = threadPoolProperties.getMaxPoolSize();
        int keepAliveSeconds = threadPoolProperties.getKeepAliveSeconds();

        log.info("========================================");
        log.info("【Nacos 配置变更检测】");
        log.info("数据源: {}", event.getName());
        log.info("最新配置:");
        log.info("  - corePoolSize: {}", threadPoolProperties.getCorePoolSize());
        log.info("  - maxPoolSize: {}", threadPoolProperties.getMaxPoolSize());
        log.info("  - keepAliveSeconds: {}", threadPoolProperties.getKeepAliveSeconds());
        log.info("========================================");

        if (corePoolSize < 0 || maxPoolSize < 1 || corePoolSize > maxPoolSize) {
            String errorMsg = String.format(
                    "线程池参数配置错误: corePoolSize=%d, maxPoolSize=%d, keepAliveSeconds=%d",
                    corePoolSize, maxPoolSize, keepAliveSeconds);
            log.error(errorMsg);
            throw new IllegalStateException(errorMsg);
        }

        customThreadPool.setCorePoolSize(corePoolSize);
        customThreadPool.setMaximumPoolSize(maxPoolSize);
        customThreadPool.setKeepAliveTime(keepAliveSeconds, TimeUnit.SECONDS);



    }
}
