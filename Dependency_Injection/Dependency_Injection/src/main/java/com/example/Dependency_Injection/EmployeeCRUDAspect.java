package com.example.Dependency_Injection;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

// each aspect should contain advice and pointcuts

@Aspect
@Component
public class EmployeeCRUDAspect {
  
	//PinPoint Expression
	
    @Before("execution(* com.example.Dependency_Injection.EmployeeManager.getEmployeeById(..))") 
    public void logBeforeVl(JoinPoint joinPoint) {
        System.out.println("EmployeeCRUDAspect.logBeforeV1() : " + joinPoint.getSignature().getName());
    }
}