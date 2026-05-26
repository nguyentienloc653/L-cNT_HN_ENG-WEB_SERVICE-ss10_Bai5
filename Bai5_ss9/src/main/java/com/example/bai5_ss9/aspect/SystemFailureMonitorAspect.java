package com.example.bai5_ss9.aspect;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
public class SystemFailureMonitorAspect {

    private static final Logger logger = LoggerFactory.getLogger(SystemFailureMonitorAspect.class);

    @AfterThrowing(
            pointcut = "execution(* com.example.bai5_ss9.service.OrderService.*(..))",
            throwing = "ex"
    )
    public void handleServiceException(Throwable ex) {
        MDC.put("requestId", UUID.randomUUID().toString());
        try {
            logger.error("SYSTEM_FAILURE detected: {}", ex.getMessage(), ex);
        } finally {
            MDC.clear();
        }
    }
}
