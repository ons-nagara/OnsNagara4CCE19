package tn.esprit.onsnagara4cce19.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* tn.esprit.onsnagara4cce19.Services..*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = pjp.proceed();
        long elapsedTime = System.currentTimeMillis() - start;

        String name = pjp.getSignature().getName();
        log.info("Méthode " + name + " exécutée en " + elapsedTime + " ms");
        if (elapsedTime > 1000) {
            log.warn("Méthode lente : " + name + " a dépassé 1000 ms (" + elapsedTime + " ms)");
        }
        return result;
    }
}