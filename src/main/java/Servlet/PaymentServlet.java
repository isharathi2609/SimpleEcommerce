package Servlet;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import Model.*;
import Service.DataStorage;
@WebServlet("/PaymentServlet")
public class PaymentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userEmail = (String) request.getSession().getAttribute("user");
        double total = 0;

        for (CartItem item : DataStorage.cartItems) {
            if (item.getUserEmail().equals(userEmail)) {
                total += item.getProduct().getPrice();
            }
        }

        DataStorage.orders.add(new Order(userEmail, total));
        DataStorage.cartItems.removeIf(item -> item.getUserEmail().equals(userEmail));

        response.sendRedirect("success.jsp");
    }
}

