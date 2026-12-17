package in.kit.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.kit.wad.dao.UserDAO;
import in.kit.wad.model.User;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);

        UserDAO dao = new UserDAO();

        if (dao.register(user)) {
            out.println("<h2>Registration Successful!</h2>");
            out.println("<p>Your account has been created.</p>");
            out.println("<a href='login.html'>Login here</a>");
        } else {
            out.println("<h2>Registration Failed!</h2>");
            out.println("<p>Username may already exist, or a database error occurred.</p>");
            out.println("<a href='signup.html'>Try again</a>");
        }

        out.println("<hr>");
        out.println("<footer>");
        out.println("Register Number: 721225ITDA02<br>");
        out.println("Server Time: " + new java.util.Date());
        out.println("</footer>");
    }
}