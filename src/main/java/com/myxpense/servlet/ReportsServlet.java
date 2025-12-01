package com.myxpense.servlet;

import com.myxpense.dao.ExpenseDAO;
import com.myxpense.model.Expense;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;

@WebServlet("/reports")
public class ReportsServlet extends HttpServlet {
    private ExpenseDAO expenseDAO = new ExpenseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int year, month;
        
        try {
            year = Integer.parseInt(request.getParameter("year"));
            month = Integer.parseInt(request.getParameter("month"));
        } catch (NumberFormatException e) {
            Calendar cal = Calendar.getInstance();
            year = cal.get(Calendar.YEAR);
            month = cal.get(Calendar.MONTH) + 1; // Calendar.MONTH is 0-based
        }
        
        List<Expense> expenses = expenseDAO.getExpensesByMonth(year, month);
        BigDecimal totalAmount = expenseDAO.getTotalAmountByMonth(year, month);
        
        request.setAttribute("expenses", expenses);
        request.setAttribute("totalAmount", totalAmount);
        request.setAttribute("year", year);
        request.setAttribute("month", month);
        request.setAttribute("monthName", getMonthName(month));
        
        request.getRequestDispatcher("/reports.jsp").forward(request, response);
    }
    
    private String getMonthName(int month) {
        String[] monthNames = {"", "January", "February", "March", "April", "May", "June",
                               "July", "August", "September", "October", "November", "December"};
        return monthNames[month];
    }
}

