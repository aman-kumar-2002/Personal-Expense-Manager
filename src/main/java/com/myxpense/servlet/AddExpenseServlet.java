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
import java.sql.Date;

@WebServlet("/addExpense")
public class AddExpenseServlet extends HttpServlet {
    private ExpenseDAO expenseDAO = new ExpenseDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            BigDecimal amount = new BigDecimal(request.getParameter("amount"));
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));
            String description = request.getParameter("description");
            Date expenseDate = Date.valueOf(request.getParameter("expenseDate"));
            
            Expense expense = new Expense();
            expense.setAmount(amount);
            expense.setCategoryId(categoryId);
            expense.setDescription(description);
            expense.setExpenseDate(expenseDate);
            
            if (expenseDAO.addExpense(expense)) {
                response.sendRedirect("dashboard?success=added");
            } else {
                response.sendRedirect("dashboard?error=failed");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("dashboard?error=invalid");
        }
    }
}

