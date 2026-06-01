package com.bootcamp.springboot.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ControllerExecutionTimeAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(ControllerExecutionTimeAspect.class);

    @Around("within(com.bootcamp.springboot..*Controller)")
    public Object logControllerExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        try {
            return joinPoint.proceed();
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            LOGGER.info(
                    "Controller method executed: {} in {} ms",
                    joinPoint.getSignature().toShortString(),
                    executionTime
            );
        }
    }
}
