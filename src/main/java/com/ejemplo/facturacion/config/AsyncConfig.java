package com.ejemplo.facturacion.config;

import java.util.concurrent.Executor;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;


@Configuration
@EnableAsync
public class AsyncConfig {
    

     @Bean(name = "facturasExecutor")
    public Executor facturasExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);     // hilos base
        executor.setMaxPoolSize(8);      // pico máximo
        executor.setQueueCapacity(100);  // cola antes de rechazar
        executor.setThreadNamePrefix("facturas-");
        executor.initialize();
        return executor;
    }
}
