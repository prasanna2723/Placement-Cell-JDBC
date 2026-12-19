package in.kce.wad.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import in.kce.wad.dao.UserDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        try {

            if (username != null && password != null
                    && dao.login(username, password)) {

                HttpSession old = request.getSession(false);

                if (old != null) {
                    old.invalidate();
                }

                HttpSession session = request.getSession();

                session.setAttribute("username", username);
                session.setMaxInactiveInterval(1800);

                response.sendRedirect("welcome");

            } else {

                response.sendRedirect("login.html?error=1");
            }

        } catch (Exception e) {

            throw new ServletException("Login failed", e);
        }
    }
}