<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>MyXpense - Monthly Reports</title>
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
            margin-bottom: 20px;
        }
        .nav-link {
            color: #667eea;
            font-weight: 500;
        }
        .nav-link:hover {
            color: #764ba2;
        }
        .total-card {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border-radius: 10px;
            padding: 30px;
            text-align: center;
        }
        .total-amount {
            font-size: 2.5rem;
            font-weight: bold;
            margin: 10px 0;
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
                    <a class="nav-link" href="viewExpenses">History</a>
                    <a class="nav-link active" href="reports">Reports</a>
                </div>
            </div>
        </nav>

        <div class="card mb-4">
            <div class="card-body">
                <h5 class="mb-3"><i class="bi bi-calendar-month"></i> Select Month</h5>
                <form method="get" action="reports" class="row g-3">
                    <div class="col-md-4">
                        <label for="year" class="form-label">Year</label>
                        <select class="form-select" id="year" name="year">
                            <c:forEach var="i" begin="2020" end="2030">
                                <option value="${i}" <c:if test="${i == year}">selected</c:if>>${i}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="col-md-4">
                        <label for="month" class="form-label">Month</label>
                        <select class="form-select" id="month" name="month">
                            <option value="1" <c:if test="${month == 1}">selected</c:if>>January</option>
                            <option value="2" <c:if test="${month == 2}">selected</c:if>>February</option>
                            <option value="3" <c:if test="${month == 3}">selected</c:if>>March</option>
                            <option value="4" <c:if test="${month == 4}">selected</c:if>>April</option>
                            <option value="5" <c:if test="${month == 5}">selected</c:if>>May</option>
                            <option value="6" <c:if test="${month == 6}">selected</c:if>>June</option>
                            <option value="7" <c:if test="${month == 7}">selected</c:if>>July</option>
                            <option value="8" <c:if test="${month == 8}">selected</c:if>>August</option>
                            <option value="9" <c:if test="${month == 9}">selected</c:if>>September</option>
                            <option value="10" <c:if test="${month == 10}">selected</c:if>>October</option>
                            <option value="11" <c:if test="${month == 11}">selected</c:if>>November</option>
                            <option value="12" <c:if test="${month == 12}">selected</c:if>>December</option>
                        </select>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label">&nbsp;</label>
                        <button type="submit" class="btn btn-primary w-100">
                            <i class="bi bi-search"></i> View Report
                        </button>
                    </div>
                </form>
            </div>
        </div>

        <div class="total-card mb-4">
            <h5>Total for ${monthName} ${year}</h5>
            <div class="total-amount">
                <fmt:formatNumber value="${totalAmount}" type="currency" currencySymbol="₹"/>
            </div>
        </div>

        <div class="card">
            <div class="card-header bg-white">
                <h5 class="mb-0"><i class="bi bi-list-ul"></i> Expenses for ${monthName} ${year}</h5>
            </div>
            <div class="card-body p-0">
                <c:choose>
                    <c:when test="${empty expenses}">
                        <div class="text-center p-5">
                            <i class="bi bi-inbox" style="font-size: 4rem; color: #ccc;"></i>
                            <p class="text-muted mt-3">No expenses found for this month.</p>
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
                                <tfoot class="table-light">
                                    <tr>
                                        <td colspan="3" class="text-end fw-bold">Total:</td>
                                        <td class="text-end fw-bold">
                                            <fmt:formatNumber value="${totalAmount}" type="currency" currencySymbol="₹"/>
                                        </td>
                                    </tr>
                                </tfoot>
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

