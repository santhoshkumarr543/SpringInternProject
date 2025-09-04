package com.hcltech.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class Myaspect {

    Logger logger=LoggerFactory.getLogger(Myaspect.class);
	
	
	@Before("execution(* com.hcltech.service.*.*(..))")//@before--advice should be excuted before the method execution
	public void before(JoinPoint jp) {
		String methodName=jp.getSignature().getName();
		logger.debug("Invoked the method "+ methodName);
				
	}
	
	@After("execution(* com.hcltech.service.*.*(..))")//@after--advice should be excueted after the method execution
	public void after(JoinPoint jp) {
		String methodName=jp.getSignature().getName();
		logger.info("Reached end of the method "+ methodName);
	
	}

	@AfterReturning(pointcut="execution(* com.hcltech.service.*.*(..))",returning="result")
	public void afterReturn(JoinPoint jp,Object result) {
		String methodName=jp.getSignature().getName();
		logger.debug("Value returned by "+ methodName+" and returned value is "+ result);
	}

	@AfterThrowing(pointcut="execution(* com.hcltech.service.*.*(..))",throwing="ex")
	public void afterThrow(JoinPoint jp,Throwable ex) {
		String methodName=jp.getSignature().getName();
		logger.error(methodName+" throws exception and message "+ex.getMessage());
	}
	
}
