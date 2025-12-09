package uz.pdp.jbv.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import uz.pdp.jbv.validation.handler.ValidPassportSeriyaValidator;
import uz.pdp.jbv.validation.handler.ValidUserPhoneNumberValidator;

import java.lang.annotation.*;

@Target({ElementType.PARAMETER, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ValidUserPhoneNumberValidator.class)
@Documented
public @interface ValidUserPhoneNumber {
    String message() default "Invalid Phone Number, Telefon raqam +998 dan boshlanib, 9 ta raqamdan iborat bolsin.......";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
