package com.codingshuttle.Web.Tutorial.annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Constraint(validatedBy = PrimeNumberValidator.class)
public @interface PrimeNumber {

    String message() default "Age Of Employee Should Be Prime Number";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
