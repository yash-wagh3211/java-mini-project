<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Banking Transaction Portal</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f6f9; margin: 0; padding: 24px; color: #333; }
        .container { max-width: 1000px; margin: auto; }
        h1 { margin-bottom: 16px; color: #1a365d; }
        .alert { padding: 12px 16px; border-radius: 6px; margin-bottom: 20px; font-weight: bold; }
        .alert-success { background: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .alert-error { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        .grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(220px, 1fr)); gap: 16px; margin-bottom: 28px; }
        .card { background: #fff; padding: 18px; border-radius: 8px; box-shadow: 0 2px 6px rgba(0,0,0,0.08); }
        .card h3 { margin-top: 0; font-size: 16px; color: #2c5282; }
        input { width: 100%; padding: 8px; margin: 6px 0 12px; box-sizing: border-box; border: 1px solid #ccc; border-radius: 4px; }
        button { width: 100%; padding: 9px; background: #2b6cb0; color: #fff; border: none; border-radius: 4px; cursor: pointer; font-weight: bold; }
        button:hover { background: #2c5282; }
        table { width: 100%; border-collapse: collapse; background: #fff; border-radius: 8px; overflow: hidden; box-shadow: 0 2px 6px rgba(0,0,0,0.08); }
        th, td { padding: 12px 16px; text-align: left; border-bottom: 1px solid #eee; }
        th { background: #1a365d; color: #fff; }
    </style>
</head>
<body>
<div class="container">
    <h1>Banking Transaction Portal</h1>

    <c:if test="${not empty success}">
        <div class="alert alert-success">${success}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-error">${error}</div>
    </c:if>

    <div class="grid">
        <!-- Create Account -->
        <div class="card">
            <h3>Create Account</h3>
            <form action="/create" method="post">
                <input type="text" name="holderName" placeholder="Holder Name" required />
                <input type="number" step="0.01" min="0" name="initialBalance" placeholder="Initial Balance (₹)" required />
                <button type="submit">Create</button>
            </form>
        </div>

        <!-- Deposit -->
        <div class="card">
            <h3>Deposit</h3>
            <form action="/deposit" method="post">
                <input type="number" name="accountId" placeholder="Account ID" required />
                <input type="number" step="0.01" min="0.01" name="amount" placeholder="Amount (₹)" required />
                <button type="submit">Deposit</button>
            </form>
        </div>

        <!-- Withdraw -->
        <div class="card">
            <h3>Withdraw</h3>
            <form action="/withdraw" method="post">
                <input type="number" name="accountId" placeholder="Account ID" required />
                <input type="number" step="0.01" min="0.01" name="amount" placeholder="Amount (₹)" required />
                <button type="submit">Withdraw</button>
            </form>
        </div>

        <!-- Transfer -->
        <div class="card">
            <h3>Fund Transfer</h3>
            <form action="/transfer" method="post">
                <input type="number" name="fromAccountId" placeholder="From Account ID" required />
                <input type="number" name="toAccountId" placeholder="To Account ID" required />
                <input type="number" step="0.01" min="0.01" name="amount" placeholder="Amount (₹)" required />
                <button type="submit">Transfer</button>
            </form>
        </div>
    </div>

    <h2>Active Accounts</h2>
    <table>
        <thead>
        <tr>
            <th>Account ID</th>
            <th>Holder Name</th>
            <th>Balance (₹)</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="acc" items="${accounts}">
            <tr>
                <td>#${acc.accountId}</td>
                <td>${acc.holderName}</td>
                <td>₹ ${acc.balance}</td>
            </tr>
        </c:forEach>
        <c:if test="${empty accounts}">
            <tr>
                <td colspan="3" style="text-align:center;">No accounts found. Create one above to begin.</td>
            </tr>
        </c:if>
        </tbody>
    </table>
</div>
</body>
</html>