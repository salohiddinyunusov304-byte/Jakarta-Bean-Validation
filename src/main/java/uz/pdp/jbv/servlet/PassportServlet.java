package uz.pdp.jbv.servlet;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import uz.pdp.jbv.entity.Passport;

import java.io.IOException;
import java.util.Set;

@WebServlet(name = "PassportServlet", value = "/passport")
public class PassportServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("doPost........");
        try(EntityManagerFactory emf = Persistence.createEntityManagerFactory("g58");
            EntityManager em = emf.createEntityManager()) {
            String country = req.getParameter("country");
            String seriya = req.getParameter("seriya");
            String jshir = req.getParameter("jshir");
            String expiryDate = req.getParameter("expiryDate");
            Integer age = Integer.valueOf(req.getParameter("age"));

            Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

            Passport passport = Passport.builder()
                    .country(country)
                    .seriya(seriya)
                    .jshir(jshir)
                    .expiryDate(expiryDate)
                    .age(age)
                    .build();

            Set<ConstraintViolation<Passport>> validate = validator.validate(passport);

            if (validate.isEmpty()) {
                em.getTransaction().begin();
                em.persist(passport);
                em.getTransaction().commit();
            } else {
                for (ConstraintViolation<Passport> cv : validate) {
                    System.out.println(cv.getPropertyPath() +
                            " :: " + cv.getMessage() +
                            " :: " + cv.getInvalidValue());
                }
            }
        }
    }
}
