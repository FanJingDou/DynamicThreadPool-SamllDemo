package org.fjd.dynamicthreadpool;

import org.fjd.dynamicthreadpool.core.CustomThreadPool;
import org.fjd.dynamicthreadpool.threadFactory.CustomThreadFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.concurrent.*;


@SpringBootApplication
public class DynamicThreadPoolApplication {

    public static void main(String[] args) {
        SpringApplication.run(DynamicThreadPoolApplication.class, args);
    }

}
