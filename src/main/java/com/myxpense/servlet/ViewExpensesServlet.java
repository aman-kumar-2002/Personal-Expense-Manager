package com.myxpense.servlet;

import com.myxpense.dao.ExpenseDAO;
import com.myxpense.model.Expense;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/viewExpenses")
public class ViewExpensesServlet extends HttpServlet {
    private ExpenseDAO expenseDAO = new ExpenseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Expense> expenses = expenseDAO.getAllExpenses();
        request.setAttribute("expenses", expenses);
        
        request.getRequestDispatcher("/history.jsp").forward(request, response);
    }
}

