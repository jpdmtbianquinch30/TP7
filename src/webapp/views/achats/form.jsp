<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <title>Achat</title>
</head>
<body style="background:#0d0d0d; margin:0; font-family:'Segoe UI',sans-serif;">

<%@ include file="../navbar.jsp" %>

<div style="max-width:500px; margin:60px auto; padding:0 24px;">
    <div style="background:#111; border:1px solid #1a1a1a; border-radius:12px; padding:36px; border-top:3px solid #e63946;">
        <h3 style="color:#fff; margin:0 0 6px; font-size:1.4rem; font-weight:800;">
            ${achat.id != null ? 'Modifier achat' : 'Nouvel achat'}
        </h3>
        <div style="width:36px; height:3px; background:#e63946; border-radius:4px; margin-bottom:28px;"></div>

        <form action="${pageContext.request.contextPath}/achats" method="post">
            <input type="hidden" name="id" value="${achat.id}"/>

            <div style="margin-bottom:18px;">
                <label style="color:#aaa; font-size:0.85rem; font-weight:600; display:block; margin-bottom:8px;">DATE</label>
                <input type="date" name="dateP"
                       style="width:100%; background:#0d0d0d; border:1px solid #2a2a2a; color:#fff; padding:12px 14px; border-radius:8px; box-sizing:border-box; outline:none;"
                       onfocus="this.style.borderColor='#e63946';"
                       onblur="this.style.borderColor='#2a2a2a';"
                       required/>
            </div>

            <div style="margin-bottom:18px;">
                <label style="color:#aaa; font-size:0.85rem; font-weight:600; display:block; margin-bottom:8px;">QUANTITE</label>
                <input type="number" name="quantity" value="${achat.quantity}"
                       style="width:100%; background:#0d0d0d; border:1px solid #2a2a2a; color:#fff; padding:12px 14px; border-radius:8px; box-sizing:border-box; outline:none;"
                       onfocus="this.style.borderColor='#e63946';"
                       onblur="this.style.borderColor='#2a2a2a';"
                       placeholder="0" step="0.01" required/>
            </div>

            <div style="margin-bottom:18px;">
                <label style="color:#aaa; font-size:0.85rem; font-weight:600; display:block; margin-bottom:8px;">PRODUIT</label>
                <select name="productId"
                        style="width:100%; background:#0d0d0d; border:1px solid #2a2a2a; color:#fff; padding:12px 14px; border-radius:8px; box-sizing:border-box; outline:none;"
                        onfocus="this.style.borderColor='#e63946';"
                        onblur="this.style.borderColor='#2a2a2a';">
                    <option value="">-- Choisir un produit --</option>
                    <c:forEach var="p" items="${produits}">
                        <option value="${p.id}"
                            ${achat.product != null and achat.product.id == p.id ? 'selected' : ''}>
                                ${p.name}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div style="margin-bottom:28px;">
                <label style="color:#aaa; font-size:0.85rem; font-weight:600; display:block; margin-bottom:8px;">USER</label>
                <select name="userId"
                        style="width:100%; background:#0d0d0d; border:1px solid #2a2a2a; color:#fff; padding:12px 14px; border-radius:8px; box-sizing:border-box; outline:none;"
                        onfocus="this.style.borderColor='#e63946';"
                        onblur="this.style.borderColor='#2a2a2a';">
                    <option value="">-- Choisir un user --</option>
                    <c:forEach var="u" items="${users}">
                        <option value="${u.id}"
                            ${achat.user != null and achat.user.id == u.id ? 'selected' : ''}>
                                ${u.email}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div style="display:flex; gap:10px;">
                <button type="submit"
                        style="background:#e63946; color:#fff; border:none; padding:12px 28px; border-radius:8px; font-weight:700; cursor:pointer;">
                    Enregistrer
                </button>
                <a href="${pageContext.request.contextPath}/achats"
                   style="background:#1a1a1a; color:#aaa; text-decoration:none; padding:12px 28px; border-radius:8px; font-weight:600;">
                    Annuler
                </a>
            </div>
        </form>
    </div>
</div>
</body>
</html>