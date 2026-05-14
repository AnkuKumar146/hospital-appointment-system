package com.hospital.controller.admin;

import com.hospital.dao.DepartmentDAO;
import com.hospital.model.Department;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/departments")
public class ManageDepartmentsServlet extends HttpServlet {
    private DepartmentDAO departmentDAO = new DepartmentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            departmentDAO.deleteDepartment(id);
            resp.sendRedirect(req.getContextPath() + "/admin/departments?success=Department deleted successfully");
            return;
        }

        req.setAttribute("departments", departmentDAO.getAllDepartments());
        req.getRequestDispatcher("/WEB-INF/jsp/admin/departments.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String description = req.getParameter("description");

        Department d = new Department();
        d.setName(name);
        d.setDescription(description);

        if (departmentDAO.addDepartment(d)) {
            resp.sendRedirect(req.getContextPath() + "/admin/departments?success=Department added successfully");
        } else {
            req.setAttribute("error", "Failed to add department");
            req.setAttribute("departments", departmentDAO.getAllDepartments());
            req.getRequestDispatcher("/WEB-INF/jsp/admin/departments.jsp").forward(req, resp);
        }
    }
}
