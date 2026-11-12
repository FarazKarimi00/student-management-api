package com.faraz.studentmanagementapi.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(2)
public class AuthorizationFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;

        String role = (String) httpRequest.getAttribute("authenticatedRole");

        String method = httpRequest.getMethod();
        String path = httpRequest.getRequestURI();

        boolean isHardDelete = method.equals("DELETE")
                && path.matches("/api/students/[0-9]+");
        boolean isSoftDelete = method.equals("PATCH")
                && path.matches("/api/students/delete-soft/[0-9]+");

        boolean isCreateDepartment = method.equals("POST")
                && path.matches("/api/departments");
        boolean isUpdateDepartment = method.equals("PUT")
                && path.matches("/api/departments/[0-9]+");
        boolean isDeleteDepartment = method.equals("DELETE")
                && path.matches("/api/departments/[0-9]+");

        boolean isCreateSportsClub = method.equals("POST")
                && path.matches("/api/sports-club");
        boolean isUpdateSportsClub = method.equals("PUT")
                && path.matches("/api/sports-club/[0-9]+");
        boolean isDeleteSportsClub = method.equals("DELETE")
                && path.matches("/api/sports-club/[0-9]+");


        if((isHardDelete || isSoftDelete) && !"ADMIN".equals(role)) {
            sendForbiddenResponse(httpResponse);
            return;
        }
        if((isCreateDepartment || isUpdateDepartment || isDeleteDepartment)
                && !"ADMIN".equals(role)) {
            sendForbiddenResponse(httpResponse);
            return;
        }
        if((isCreateSportsClub || isUpdateSportsClub || isDeleteSportsClub)
                && !"ADMIN".equals(role)) {
            sendForbiddenResponse(httpResponse);
            return;
        }

        filterChain.doFilter(servletRequest, servletResponse);
    }

    private void sendForbiddenResponse(HttpServletResponse response) throws IOException{
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json");
        response.getWriter().write(
                "{\n" +
                        "    \"success\" : false,\n" +
                        "    \"message\" : \"Access denied. ADMIN role required.\"\n" +
                        "}\n"
        );
    }
}
