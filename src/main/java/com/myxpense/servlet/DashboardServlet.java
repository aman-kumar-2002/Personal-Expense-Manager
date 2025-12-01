package com.myxpense.servlet;

import com.myxpense.dao.CategoryDAO;
import com.myxpense.dao.ExpenseDAO;
import com.myxpense.model.Category;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private ExpenseDAO expenseDAO = new ExpenseDAO();
    private CategoryDAO categoryDAO = new CategoryDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Date today = new Date(System.currentTimeMillis());
        BigDecimal todayTotal = expenseDAO.getTotalAmountByDate(today);
        List<Category> categories = categoryDAO.getAllCategories();
        
        request.setAttribute("todayTotal", todayTotal);
        request.setAttribute("categories", categories);
        request.setAttribute("today", today);
        
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}

