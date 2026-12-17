
package in.kit.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kit.wad.dao.UserDAO;
import in.kit.wad.model.User;

@WebServlet("/HostelWelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String username = (String) session.getAttribute("username");

        UserDAO dao = new UserDAO();
        List<User> users = dao.getAllUsers();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Hostel Dashboard</title>");

        out.println("<style>");

        out.println("* { box-sizing: border-box; }");

        out.println("body {");
        out.println("margin: 0;");
        out.println("font-family: 'Segoe UI', Arial, sans-serif;");
        out.println("background: linear-gradient(135deg, #172554, #4338ca, #7c3aed);");
        out.println("min-height: 100vh;");
        out.println("padding: 40px 20px;");
        out.println("}");

        out.println(".container {");
        out.println("max-width: 850px;");
        out.println("margin: auto;");
        out.println("background: white;");
        out.println("padding: 35px;");
        out.println("border-radius: 18px;");
        out.println("box-shadow: 0 15px 40px rgba(0,0,0,0.25);");
        out.println("}");

        out.println("h2 { color: #1e1b4b; margin-bottom: 8px; }");

        out.println(".subtitle {");
        out.println("color: #777;");
        out.println("margin-bottom: 28px;");
        out.println("}");

        out.println("h3 { color: #3730a3; margin-bottom: 15px; }");

        out.println("table {");
        out.println("width: 100%;");
        out.println("border-collapse: collapse;");
        out.println("margin-top: 15px;");
        out.println("}");

        out.println("th {");
        out.println("background: #4f46e5;");
        out.println("color: white;");
        out.println("text-align: left;");
        out.println("}");

        out.println("th, td {");
        out.println("padding: 14px;");
        out.println("border-bottom: 1px solid #e5e7eb;");
        out.println("}");

        out.println("tr:nth-child(even) { background: #f5f3ff; }");

        out.println("tr:hover { background: #ede9fe; }");

        out.println(".actions { margin-top: 25px; }");

        out.println(".button {");
        out.println("display: inline-block;");
        out.println("background: #4f46e5;");
        out.println("color: white;");
        out.println("padding: 11px 20px;");
        out.println("border-radius: 8px;");
        out.println("text-decoration: none;");
        out.println("font-weight: 600;");
        out.println("}");

        out.println(".button:hover { background: #3730a3; }");

        out.println("footer {");
        out.println("text-align: center;");
        out.println("color: #888;");
        out.println("font-size: 12px;");
        out.println("margin-top: 30px;");
        out.println("line-height: 1.8;");
        out.println("}");

        out.println("</style>");
        out.println("</head>");

        out.println("<body>");
        out.println("<div class='container'>");

        out.println("<h2>Welcome, " + username + "!</h2>");
        out.println("<p class='subtitle'>You have successfully logged in to the Hostel Portal.</p>");

        out.println("<h3>Registered Hostel Users</h3>");

        out.println("<table>");
        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("</tr>");

        for (User user : users) {
            out.println("<tr>");
            out.println("<td>" + user.getId() + "</td>");
            out.println("<td>" + user.getUsername() + "</td>");
            out.println("<td>" + user.getEmail() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<div class='actions'>");
        out.println("<a class='button' href='login.html'>Back to Login</a>");
        out.println("</div>");

        out.println("<footer>");
        out.println("Register Number: 721225ITDA02<br>");
        out.println("Server Time: " + new java.util.Date());
        out.println("</footer>");

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
