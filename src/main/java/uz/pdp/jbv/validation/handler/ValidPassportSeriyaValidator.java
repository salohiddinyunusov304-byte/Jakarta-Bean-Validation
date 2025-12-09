package uz.pdp.jbv.validation.handler;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import uz.pdp.jbv.entity.Passport;
import uz.pdp.jbv.validation.ValidPassportSeriya;

public class ValidPassportSeriyaValidator implements ConstraintValidator<ValidPassportSeriya, String> {
    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        try(EntityManagerFactory emf = Persistence.createEntityManagerFactory("g58");
            EntityManager em = emf.createEntityManager()) {
            Query query = em.createQuery("from Passport where seriya = :seriya limit 1");
            query.setParameter("seriya", s);
            Passport singleResult = (Passport) query.getSingleResult();

            if (singleResult == null) {
                return true;
            } else {
                return false;
            }
        }
    }
}
