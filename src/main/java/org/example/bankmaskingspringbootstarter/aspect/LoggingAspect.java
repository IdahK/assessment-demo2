package org.example.bankmaskingspringbootstarter.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.bankmaskingspringbootstarter.service.MaskingService;

@Aspect
public record LoggingAspect(MaskingService maskingService) {

    @Around("execution(* org.slf4j.Logger.*(..))")
    public Object maskLogs(ProceedingJoinPoint pjp)
            throws Throwable {
        Object[] args = pjp.getArgs();
        for (int i = 0; i < args.length; i++) {
            args[i] = maskingService.applyMasking(args[i]);
        }
        return pjp.proceed(args);
    }

}
