<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>MyXpense - Expense History</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">
    <style>
        body {
            background-color: #f5f5f5;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        .main-container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
        }
        .card {
            border: none;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        .nav-link {
            color: #667eea;
            font-weight: 500;
        }
        .nav-link:hover {
            color: #764ba2;
        }
        .table {
            background: white;
        }
        .badge {
            padding: 6px 12px;
        }
    </style>
</head>
<body>
    <div class="main-container">
        <nav class="navbar navbar-expand-lg navbar-light bg-white rounded mb-4" style="box-shadow: 0 2px 10px rgba(0,0,0,0.1);">
            <div class="container-fluid">
                <a class="navbar-brand fw-bold" href="dashboard" style="color: #667eea;">
                    <i class="bi bi-wallet2"></i> MyXpense
                </a>
                <div class="navbar-nav ms-auto">
                    <a class="nav-link" href="dashboard">Dashboard</a>
                    <a class="nav-link active" href="viewExpenses">History</a>
                    <a class="nav-link" href="reports">Reports</a>
                </div>
            </div>
        </nav>

        <div class="card">
            <div class="card-header bg-white">
                <h4 class="mb-0"><i class="bi bi-clock-history"></i> Expense History</h4>
            </div>
            <div class="card-body p-0">
                <c:choose>
                    <c:when test="${empty expenses}">
                        <div class="text-center p-5">
                            <i class="bi bi-inbox" style="font-size: 4rem; color: #ccc;"></i>
                            <p class="text-muted mt-3">No expenses found. Start adding expenses to see them here.</p>
                            <a href="dashboard" class="btn btn-primary">
                                <i class="bi bi-plus-circle"></i> Add Expense
                            </a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="table-responsive">
                            <table class="table table-hover mb-0">
                                <thead class="table-light">
                                    <tr>
                                        <th>Date</th>
                                        <th>Category</th>
                                        <th>Description</th>
                                        <th class="text-end">Amount</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="expense" items="${expenses}">
                                        <tr>
                                            <td><fmt:formatDate value="${expense.expenseDate}" pattern="MMM dd, yyyy"/></td>
                                            <td>
                                                <span class="badge bg-primary">${expense.categoryName}</span>
                                            </td>
                                            <td>${expense.description}</td>
                                            <td class="text-end fw-bold">
                                                <fmt:formatNumber value="${expense.amount}" type="currency" currencySymbol="₹"/>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

