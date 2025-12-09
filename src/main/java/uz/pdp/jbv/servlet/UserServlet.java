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
import uz.pdp.jbv.entity.User;

import java.io.IOException;
import java.util.Set;

@WebServlet(name = "UserServlet", value = "/user")
public class UserServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("doPost...........");
        try(EntityManagerFactory emf = Persistence.createEntityManagerFactory("g58");
            EntityManager em = emf.createEntityManager()) {
            String fullName = req.getParameter("fullName");
            String email = req.getParameter("email");
            String phoneNumber = req.getParameter("phoneNumber");

            Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

            User user = User.builder().fullName(fullName).email(email).phoneNumber(phoneNumber).build();

            Set<ConstraintViolation<User>> validate = validator.validate(user);

            if (validate.isEmpty()) {
                em.getTransaction().begin();
                em.persist(user);
                em.getTransaction().commit();
                System.out.println("User created successfully.........");
            }
            else {
                for (ConstraintViolation<User> cv : validate) {
                    System.out.println(cv.getPropertyPath() +
                            " :: " + cv.getMessage() +
                            " :: " + cv.getInvalidValue());
                }
            }
        }
    }
}
