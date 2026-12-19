package in.kce.wad.servlet;

import java.io.*;
import java.util.List;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {

    private String safe(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");
        response.setHeader("Cache-Control", "no-store");

        try {

            UserDAO dao = new UserDAO();
            List<User> users = dao.getAllUsers();

            PrintWriter out = response.getWriter();

            out.println("<html><head>");
            out.println("<title>Placement Cell</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head><body>");

            out.println("<div class='dashboard'>");

            out.println("<h2>Welcome, "
                + safe((String) session.getAttribute("username"))
                + "!</h2>");

            out.println("<p class='success'>Login successful.</p>");

            out.println("<h3>Registered Candidates</h3>");

            out.println("<div style='overflow-x:auto'>");
            out.println("<table>");

            out.println("<tr>"
                + "<th>ID</th>"
                + "<th>Username</th>"
                + "<th>Email</th>"
                + "<th>CGPA</th>"
                + "<th>Skills</th>"
                + "<th>Company</th>"
                + "<th>Role</th>"
                + "<th>Created</th>"
                + "</tr>");

            for (User u : users) {

                out.println("<tr>");

                out.println("<td>" + u.getId() + "</td>");
                out.println("<td>" + safe(u.getUsername()) + "</td>");
                out.println("<td>" + safe(u.getEmail()) + "</td>");
                out.println("<td>" + u.getCgpa() + "</td>");
                out.println("<td>" + safe(u.getSkills()) + "</td>");
                out.println("<td>" + safe(u.getCompany()) + "</td>");
                out.println("<td>" + safe(u.getRole()) + "</td>");
                out.println("<td>" + safe(u.getCreatedAt()) + "</td>");

                out.println("</tr>");
            }

            out.println("</table></div>");

            out.println("<p><a href='logout'>Logout</a></p>");

            out.println("<footer>Register Number: YOUR_REG_NO"
                + "</footer>");

            out.println("</div></body></html>");

        } catch (Exception e) {

            throw new ServletException("Unable to list users", e);
        }
    }
}