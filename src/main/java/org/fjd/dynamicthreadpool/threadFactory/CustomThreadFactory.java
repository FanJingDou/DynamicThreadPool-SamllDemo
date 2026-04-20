package org.fjd.dynamicthreadpool.threadFactory;

import java.util.concurrent.ThreadFactory;

/**
 * @Program: DynamicThreadPool
 * @ClassName: CustomThreadFactory
 * @Author: FanJD
 * @Date: 2026-04-19 20:36:34
 * @JDKVersion: 21
 * @Version 1.0
 * @Description
 */

public class CustomThreadFactory implements ThreadFactory {
    @Override
    public Thread newThread(Runnable r) {
        Thread t= new Thread();
        t.setName("自定义线程池："+t.threadId());
        return t;
    }
}
