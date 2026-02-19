<%@ page import="Service.DataStorage,Model.CartItem" %>

<h2>Your Cart</h2>

<%
String user = (String) session.getAttribute("user");
double total = 0;

for(CartItem item : DataStorage.cartItems){
    if(item.getUserEmail().equals(user)){
        out.println(item.getProduct().getName() + " - ₹" + item.getProduct().getPrice()+"<br>");
        total += item.getProduct().getPrice();
    }
}
%>

<h3>Total: ₹ <%= total %></h3>

<form action="payment.jsp">
<button type="submit">Proceed to Payment</button>
</form>
