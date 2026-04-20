package org.fjd.dynamicthreadpool.threadFactory;

import java.util.concurrent.ThreadFactory;


public class CustomThreadFactory implements ThreadFactory {
    @Override
    public Thread newThread(Runnable r) {
        Thread t= new Thread(r);
        t.setName("自定义线程池："+t.threadId());
        return t;
    }
}
