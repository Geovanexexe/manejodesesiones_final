/*
 * Estudiante: Geovany
 * Clase: FacturaServlet
 * Descripción: Servlet que genera una vista de factura a partir de los
 *              productos almacenados en el carrito de compras. La factura
 *              se muestra en HTML para que el usuario pueda imprimirla
 *              o guardarla como PDF desde el navegador.
 */
package org.geovany.webapp.manejosesion.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.geovany.webapp.manejosesion.models.DetalleCarro;
import org.geovany.webapp.manejosesion.models.ItemCarro;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/factura")
public class FacturaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Como estudiante, primero recupero la sesión actual del usuario
        HttpSession session = req.getSession(false);

        // Traigo el detalle del carro desde la sesión
        DetalleCarro detalleCarro = session != null
                ? (DetalleCarro) session.getAttribute("carro")
                : null;

        resp.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("    <meta charset='UTF-8'>");
            out.println("    <title>Factura de compra</title>");
            out.println("    <link rel='stylesheet' href='" + req.getContextPath() + "/css/styles.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='header'><h1>Factura de compra</h1></div>");
            out.println("<div class='container'>");

            if (detalleCarro == null || detalleCarro.getItem().isEmpty()) {
                out.println("<p class='alert alert-error'>No hay productos en el carro, no se puede generar la factura.</p>");
            } else {
                out.println("<p>Esta factura se puede imprimir o guardar como PDF usando la opción de impresión del navegador.</p>");
                out.println("<table class='table'>");
                out.println("<tr>");
                out.println("  <th>Id producto</th>");
                out.println("  <th>Nombre</th>");
                out.println("  <th>Precio</th>");
                out.println("  <th>Cantidad</th>");
                out.println("  <th>Subtotal</th>");
                out.println("</tr>");

                for (ItemCarro item : detalleCarro.getItem()) {
                    out.println("<tr>");
                    out.println("  <td>" + item.getProducto().getId() + "</td>");
                    out.println("  <td>" + item.getProducto().getNombreProducto() + "</td>");
                    out.println("  <td>" + item.getProducto().getPrecio() + "</td>");
                    out.println("  <td>" + item.getCantidad() + "</td>");
                    out.println("  <td>" + item.getSubtotal() + "</td>");
                    out.println("</tr>");
                }

                out.println("<tr>");
                out.println("  <td colspan='4' style='text-align:right'><strong>Total:</strong></td>");
                out.println("  <td><strong>" + detalleCarro.getTotal() + "</strong></td>");
                out.println("</tr>");
                out.println("</table>");

                out.println("<p class='actions'>");
                out.println("  <button class='btn btn-primary' onclick='window.print()'>Imprimir / Guardar como PDF</button>");
                out.println("  <a class='btn btn-secondary' href='" + req.getContextPath() + "/ver-carro'>Volver al carrito</a>");
                out.println("</p>");
            }

            out.println("</div>");
            out.println("<footer>Proyecto manejo de sesiones - Geovany</footer>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
