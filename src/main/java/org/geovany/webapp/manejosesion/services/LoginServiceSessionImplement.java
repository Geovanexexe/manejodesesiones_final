/*
 * Estudiante: Geovany
 * Clase: LoginServiceSessionImplement
 * Descripción: Servicio que contiene la lógica de negocio para trabajar con los datos del modelo.
 */

package org.geovany.webapp.manejosesion.services;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.util.Optional;

public class LoginServiceSessionImplement implements LoginService {
    @Override
    public Optional<String> getUsername(HttpServletRequest request) {
        //Obtengo la sesión
        HttpSession session = request.getSession();
        String username = (String) session.getAttribute("username");
        if (username != null) {
            return Optional.of(username);
        }
        return Optional.empty();
    }
}
