<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <title>Achats</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet"/>
</head>
<body style="background:#0d0d0d; margin:0; font-family:'Segoe UI',sans-serif;">

<%@ include file="../navbar.jsp" %>

<div style="max-width:1100px; margin:40px auto; padding:0 24px;">
    <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:28px;">
        <div>
            <h2 style="color:#fff; margin:0; font-size:1.8rem; font-weight:800;">Achats</h2>
            <p style="color:#555; margin:4px 0 0;">Liste des achats</p>
        </div>
        <a href="${pageContext.request.contextPath}/achats/new"
           style="background:#e63946; color:#fff; text-decoration:none; padding:10px 22px; border-radius:8px; font-weight:700;">
            <i class="bi bi-plus-lg"></i> Nouveau
        </a>
    </div>

    <div style="background:#111; border:1px solid #1a1a1a; border-radius:12px; overflow:hidden;">
        <table style="width:100%; border-collapse:collapse;">
            <thead>
            <tr style="background:#e63946;">
                <th style="padding:14px 20px; color:#fff; text-align:left;">#</th>
                <th style="padding:14px 20px; color:#fff; text-align:left;">Date</th>
                <th style="padding:14px 20px; color:#fff; text-align:left;">Quantite</th>
                <th style="padding:14px 20px; color:#fff; text-align:left;">Produit</th>
                <th style="padding:14px 20px; color:#fff; text-align:left;">User</th>
                <th style="padding:14px 20px; color:#fff; text-align:center;">Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="a" items="${achats}">
                <tr style="border-bottom:1px solid #1a1a1a;"
                    onmouseover="this.style.background='#161616';"
                    onmouseout="this.style.background='transparent';">
                    <td style="padding:14px 20px; color:#666;">${a.id}</td>
                    <td style="padding:14px 20px; color:#aaa;">${a.dateP}</td>
                    <td style="padding:14px 20px; color:#fff;">${a.quantity}</td>
                    <td style="padding:14px 20px; color:#e63946; font-weight:600;">${a.product != null ? a.product.name : '-'}</td>
                    <td style="padding:14px 20px; color:#555;">${a.user != null ? a.user.email : '-'}</td>
                    <td style="padding:14px 20px; text-align:center;">
                        <a href="${pageContext.request.contextPath}/achats/edit?id=${a.id}"
                           style="background:#1a1a1a; color:#e63946; text-decoration:none; padding:6px 14px; border-radius:6px; border:1px solid #e63946; font-size:0.85rem; margin-right:6px;">
                            <i class="bi bi-pencil"></i>
                        </a>
                        <a href="${pageContext.request.contextPath}/achats/delete?id=${a.id}"
                           style="background:#e63946; color:#fff; text-decoration:none; padding:6px 14px; border-radius:6px; font-size:0.85rem;"
                           onclick="return confirm('Supprimer ?')">
                            <i class="bi bi-trash"></i>
                        </a>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty achats}">
                <tr>
                    <td colspan="6" style="padding:40px; text-align:center; color:#333;">
                        <i class="bi bi-inbox" style="font-size:2rem; display:block; margin-bottom:8px;"></i>
                        Aucun achat trouve.
                    </td>
                </tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>