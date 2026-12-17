package in.kit.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kit.wad.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            response.sendRedirect("HostelWelcomeServlet");

        } else {

            out.println("<h2>Login Failed!</h2>");
            out.println("<p>Incorrect username or password.</p>");

            out.println("<form action='LoginServlet' method='post'>");

            out.println("Username: <input type='text' name='username' required><br><br>");
            out.println("Password: <input type='password' name='password' required><br><br>");

            out.println("<input type='submit' value='Login'>");
            out.println("</form>");

            out.println("<a href='signup.html'>Create an account</a>");

            out.println("<hr>");
            out.println("Register Number: 721225ITDA02<br>");
            out.println("Server Time: " + new java.util.Date());
        }
    }
}