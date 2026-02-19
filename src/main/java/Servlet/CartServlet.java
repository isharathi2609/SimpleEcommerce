package Servlet;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import Model.*;
import Service.DataStorage;
@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int productId = Integer.parseInt(request.getParameter("productId"));
        String userEmail = (String) request.getSession().getAttribute("user");

        for (Product p : DataStorage.products) {
            if (p.getId() == productId) {
                DataStorage.cartItems.add(new CartItem(userEmail, p));
                break;
            }
        }

        response.sendRedirect("cart.jsp");
    }
}

