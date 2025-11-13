<%--
  Created by IntelliJ IDEA.
  User: ADMIN-ITQ
  Date: 12/11/2025
  Time: 22:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" import="org.elvis.webapp.manejosesion.models.*" %>
<%@ page import="org.geovany.webapp.manejosesion.models.DetalleCarro" %>
<%@ page import="org.geovany.webapp.manejosesion.models.ItemCarro" %>
<%--Traemos la sesion Scriplets--%>
<%
    DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro");

%>

<html>
<head>
    <title>Carro de Compras</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">

</head>

<body>
<div class="header"><h1>Carro de Compras</h1></div>
<div class="container">
<h1>Carro de Compras</h1>

<%
    if (detalleCarro == null || detalleCarro.getItem().isEmpty()) {%>
<p> Lo sentimos no hay productos en el carro de compras</p>
<%} else {%>
<table class="table">
    <tr>
        <td>id Producto</td>
        <td> nombre</td>
        <td>precio</td>
        <td>cantidad</td>
        <td>subtotal</td>

    </tr>
    <%
        for (ItemCarro item : detalleCarro.getItem()) {%>
    <tr>
        <td><%=item.getProducto().getId()%>
        </td>
        <td><%=item.getProducto().getNombreProducto()%>
        </td>
        <td><%=item.getProducto().getPrecio()%>
        </td>
        <td><%=item.getCantidad()%>
        </td>
        <td><%=item.getSubtotal()%>
        </td>
    </tr>
    <% }%>
    <tr>
        <td colspan="4" style="text-align: right">Total:</td>
        <td><%=detalleCarro.getTotal()%>
        </td>
    </tr>
</table>


<%}%>
<p class="actions">
    <a class="btn btn-primary" href="<%=request.getContextPath()%>/productos">Seguir comprando</a>
    <a class="btn btn-secondary" href="<%=request.getContextPath()%>/factura">Imprimir factura</a>
</p>
<p><a class="btn btn-secondary" href="<%=request.getContextPath()%>/index.html">Volver al inicio</a></p>
</div>
<footer>Proyecto manejo de sesiones - Geovany</footer>
</body>
</html>
