package com.example.adam.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import org.apache.logging.log4j.*;



@Component
@Aspect

public class LoggingAspect {
    private static final Logger l= LogManager.getLogger(LoggingAspect.class);
    @After("execution(* com.example.adam.service.serviceImpl.add*(..))")
    public void logMethode(JoinPoint joinPoint ){
        l.info("methode execute");
    }
}
