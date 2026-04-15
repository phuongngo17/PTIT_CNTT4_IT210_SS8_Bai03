package org.example.bai03.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOfTenThousandValidator
        implements ConstraintValidator<MultipleOfTenThousand, Long> {

    @Override
    public boolean isValid(Long value, ConstraintValidatorContext context) {

        //null để annotation khác xử lý
        if (value == null) {
            return true;
        }

        //số âm
        if (value < 0) {
            return false;
        }

        //không chia hết cho 10.000
        return value % 10000 == 0;
    }
}