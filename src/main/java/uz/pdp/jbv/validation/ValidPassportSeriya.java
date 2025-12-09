package uz.pdp.jbv.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import uz.pdp.jbv.validation.handler.ValidPassportSeriyaValidator;

import java.lang.annotation.*;

@Target({ElementType.PARAMETER, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ValidPassportSeriyaValidator.class)
@Documented
public @interface ValidPassportSeriya {
    String message() default "Invalid Passport Seriya, Bunday seriya mavjud";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
