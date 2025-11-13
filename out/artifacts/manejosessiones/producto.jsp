<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="org.geovany.webapp.manejosesion.models.Producto" %>
<%@ page import="org.geovany.webapp.manejosesion.models.Categoria" %>
<%
    // Datos enviados desde ProductoServlet
    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
    String username = (String) request.getAttribute("username");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Listado de productos</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/styles.css">
</head>
<body>
<div class="header">
    <h1>Sistema de Compras</h1>
    <p>Listado de productos</p>
</div>

<div class="container">
    <div class="card">
        <h2>Productos disponibles</h2>

        <% if (username != null) { %>
            <p>Hola, <strong><%= username %></strong>. Puedes agregar productos al carrito.</p>
        <% } else { %>
            <p>Para agregar productos al carrito debes iniciar sesión.</p>
        <% } %>

        <table class="table">
            <thead>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Categoría</th>
                <th>Descripción</th>
                <th>Precio</th>
                <% if (username != null) { %>
                    <th>Acciones</th>
                <% } %>
            </tr>
            </thead>
            <tbody>
            <% if (productos != null && !productos.isEmpty()) {
                   for (Producto p : productos) {
                       Categoria c = p.getCategoria();
            %>
                <tr>
                    <td><%= p.getId() %></td>
                    <td><%= p.getNombreProducto() %></td>
                    <td><%= (c != null ? c.getNombre() : "Sin categoría") %></td>
                    <td><%= p.getDescripcion() %></td>
                    <td>$ <%= String.format("%.2f", p.getPrecio()) %></td>
                    <% if (username != null) { %>
                        <td>
                            <a class="btn btn-primary"
                               href="<%=request.getContextPath()%>/agregar-carro?id=<%= p.getId() %>">
                                Agregar al carrito
                            </a>
                        </td>
                    <% } %>
                </tr>
            <%   }
               } else { %>
                <tr>
                    <td colspan="6">No hay productos registrados en la base de datos.</td>
                </tr>
            <% } %>
            </tbody>
        </table>

        <div class="actions" style="margin-top: 1.5rem;">
            <a class="btn btn-secondary" href="<%=request.getContextPath()%>/index.html">Volver al inicio</a>
            <a class="btn btn-secondary" href="<%=request.getContextPath()%>/ver-carro">Ver carrito</a>
            <% if (username == null) { %>
                <a class="btn btn-primary" href="<%=request.getContextPath()%>/login.jsp">Login</a>
            <% } else { %>
                <a class="btn btn-danger" href="<%=request.getContextPath()%>/logout">Logout</a>
            <% } %>
        </div>
    </div>
</div>

<footer class="footer">
    <p>Proyecto manejo de sesiones - Geovany</p>
</footer>
</body>
</html>
