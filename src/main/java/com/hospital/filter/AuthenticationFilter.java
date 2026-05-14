package com.hospital.filter;

import com.hospital.model.User;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String path = req.getRequestURI().substring(req.getContextPath().length());
        
        // Allow static resources and public pages
        if (path.startsWith("/css/") || path.startsWith("/js/") || path.startsWith("/images/") 
            || path.equals("/") || path.equals("/login") || path.equals("/register") || path.equals("/index.jsp")) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        if (user == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // Role-based access control
        if (path.startsWith("/admin/") && !"admin".equals(user.getRole())) {
            res.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied: Admins Only");
            return;
        }
        
        if (path.startsWith("/doctor/") && !"doctor".equals(user.getRole())) {
            res.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied: Doctors Only");
            return;
        }
        
        if (path.startsWith("/patient/") && !"patient".equals(user.getRole())) {
            res.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied: Patients Only");
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}
