package in.kce.wad.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import in.kce.wad.model.User;
import in.kce.wad.dao.UserDAO;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {

            User u = new User();

            u.setUsername(request.getParameter("username"));
            u.setPassword(request.getParameter("password"));
            u.setEmail(request.getParameter("email"));
            u.setCgpa(Double.parseDouble(
                request.getParameter("cgpa")));
            u.setSkills(request.getParameter("skills"));
            u.setCompany(request.getParameter("company"));
            u.setRole(request.getParameter("role"));

            if (u.getUsername() == null ||
                u.getUsername().trim().isEmpty() ||
                u.getPassword() == null ||
                u.getPassword().length() < 8 ||
                u.getEmail() == null ||
                !u.getEmail().contains("@") ||
                !Double.isFinite(u.getCgpa()) ||
                u.getCgpa() < 0 || u.getCgpa() > 10) {

                response.sendRedirect("signup.html?invalid=1");
                return;
            }

            UserDAO dao = new UserDAO();

            if (dao.register(u)) {

                response.sendRedirect("login.html?success=1");

            } else {

                response.sendRedirect("signup.html?error=1");
            }

        } catch (NumberFormatException e) {

            response.sendRedirect("signup.html?invalid=1");

        } catch (Exception e) {

            throw new ServletException("Registration failed", e);
        }
    }
}