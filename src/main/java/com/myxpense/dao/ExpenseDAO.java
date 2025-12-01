package com.myxpense.dao;

import com.myxpense.model.Expense;
import com.myxpense.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {
    
    public boolean addExpense(Expense expense) {
        String sql = "INSERT INTO expenses (amount, category_id, description, expense_date) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setBigDecimal(1, expense.getAmount());
            pstmt.setInt(2, expense.getCategoryId());
            pstmt.setString(3, expense.getDescription());
            pstmt.setDate(4, expense.getExpenseDate());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Expense> getAllExpenses() {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT e.*, c.name as category_name FROM expenses e " +
                     "JOIN categories c ON e.category_id = c.id " +
                     "ORDER BY e.expense_date DESC, e.created_at DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Expense expense = new Expense();
                expense.setId(rs.getInt("id"));
                expense.setAmount(rs.getBigDecimal("amount"));
                expense.setCategoryId(rs.getInt("category_id"));
                expense.setCategoryName(rs.getString("category_name"));
                expense.setDescription(rs.getString("description"));
                expense.setExpenseDate(rs.getDate("expense_date"));
                expense.setCreatedAt(rs.getDate("created_at"));
                expenses.add(expense);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return expenses;
    }
    
    public List<Expense> getExpensesByDate(Date date) {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT e.*, c.name as category_name FROM expenses e " +
                     "JOIN categories c ON e.category_id = c.id " +
                     "WHERE e.expense_date = ? " +
                     "ORDER BY e.created_at DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, date);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Expense expense = new Expense();
                expense.setId(rs.getInt("id"));
                expense.setAmount(rs.getBigDecimal("amount"));
                expense.setCategoryId(rs.getInt("category_id"));
                expense.setCategoryName(rs.getString("category_name"));
                expense.setDescription(rs.getString("description"));
                expense.setExpenseDate(rs.getDate("expense_date"));
                expense.setCreatedAt(rs.getDate("created_at"));
                expenses.add(expense);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return expenses;
    }
    
    public BigDecimal getTotalAmountByDate(Date date) {
        BigDecimal total = BigDecimal.ZERO;
        String sql = "SELECT COALESCE(SUM(amount), 0) as total FROM expenses WHERE expense_date = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, date);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                total = rs.getBigDecimal("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return total;
    }
    
    public List<Expense> getExpensesByMonth(int year, int month) {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT e.*, c.name as category_name FROM expenses e " +
                     "JOIN categories c ON e.category_id = c.id " +
                     "WHERE YEAR(e.expense_date) = ? AND MONTH(e.expense_date) = ? " +
                     "ORDER BY e.expense_date DESC, e.created_at DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, year);
            pstmt.setInt(2, month);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Expense expense = new Expense();
                expense.setId(rs.getInt("id"));
                expense.setAmount(rs.getBigDecimal("amount"));
                expense.setCategoryId(rs.getInt("category_id"));
                expense.setCategoryName(rs.getString("category_name"));
                expense.setDescription(rs.getString("description"));
                expense.setExpenseDate(rs.getDate("expense_date"));
                expense.setCreatedAt(rs.getDate("created_at"));
                expenses.add(expense);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return expenses;
    }
    
    public BigDecimal getTotalAmountByMonth(int year, int month) {
        BigDecimal total = BigDecimal.ZERO;
        String sql = "SELECT COALESCE(SUM(amount), 0) as total FROM expenses " +
                     "WHERE YEAR(expense_date) = ? AND MONTH(expense_date) = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, year);
            pstmt.setInt(2, month);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                total = rs.getBigDecimal("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return total;
    }
}

