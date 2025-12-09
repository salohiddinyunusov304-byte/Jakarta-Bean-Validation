package uz.pdp.jbv.validation.handler;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import uz.pdp.jbv.entity.Passport;
import uz.pdp.jbv.validation.ValidPassportSeriya;
import uz.pdp.jbv.validation.ValidUserPhoneNumber;

public class ValidUserPhoneNumberValidator implements ConstraintValidator<ValidUserPhoneNumber, String> {
    @Override
    public boolean isValid(String phone, ConstraintValidatorContext constraintValidatorContext) {
        if (phone == null) {
            return false;
        }

        return phone.matches("\\+998[0-9]{9}");
    }
}
