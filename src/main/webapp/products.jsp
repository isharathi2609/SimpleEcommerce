<%@ page import="Service.DataStorage,Model.Product" %>

<h2>Products</h2>

<%
for(Product p : DataStorage.products){
%>
<div>
<h3><%= p.getName() %></h3>
<p><%= p.getDescription() %></p>
<p>₹ <%= p.getPrice() %></p>

<form action="CartServlet" method="post">
<input type="hidden" name="productId" value="<%= p.getId() %>">
<button type="submit">Add to Cart</button>
</form>
</div>
<hr>
<% } %>

<a href="cart.jsp">Go to Cart</a>
