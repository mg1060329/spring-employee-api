package com.codingshuttle.Web.Tutorial.annotations;

import com.codingshuttle.Web.Tutorial.annotations.PrimeNumber;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PrimeNumberValidator implements ConstraintValidator<PrimeNumber, Integer> {
    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        if (value == null || value < 2) return false;  // Null ya < 2 nahi allowed
        for (int i = 2; i * i <= value; i++) {
            if (value % i == 0) return false;  // Agar divisible hai, prime nahi
        }
        return true;  // Prime hai
    }
}