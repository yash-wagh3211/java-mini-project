package com.bank.banking_portal.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class TransactionMonitoringAspect {

    private static final Logger logger = LoggerFactory.getLogger(TransactionMonitoringAspect.class);

    @Around("execution(* com.bank.banking_portal.service.BankService.*(..))")
    public Object monitorTransaction(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());
        long startTime = System.currentTimeMillis();

        logger.info("[AOP-TX-START] Method: {} | Args: {}", methodName, args);

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - startTime;
            logger.info("[AOP-TX-SUCCESS] Method: {} | Execution Time: {} ms", methodName, duration);
            return result;
        } catch (Throwable ex) {
            long duration = System.currentTimeMillis() - startTime;
            logger.error("[AOP-TX-FAILED] Method: {} | Reason: {} | Execution Time: {} ms",
                    methodName, ex.getMessage(), duration);
            throw ex; // Rethrow so @Transactional rolls back and Controller handles the error
        }
    }
}