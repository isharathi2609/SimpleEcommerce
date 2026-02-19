package Servlet;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import Model.User;
import Service.DataStorage;
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        for (User user : DataStorage.users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                request.getSession().setAttribute("user", email);
                response.sendRedirect("products.jsp");
                return;
            }
        }

        response.getWriter().println("Invalid Credentials");
    }
}
