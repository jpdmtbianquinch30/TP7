<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <title>TP7 JEE</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet"/>
</head>
<body style="background:#0d0d0d; margin:0; font-family:'Segoe UI',sans-serif;">

<%@ include file="views/navbar.jsp" %>

<div style="max-width:1000px; margin:80px auto; padding:0 24px; text-align:center;">
    <div style="margin-bottom:16px;">
        <span style="color:#e63946; font-size:3rem;">&#9632;</span>
    </div>
    <h1 style="color:#ffffff; font-size:2.8rem; font-weight:800; margin:0 0 8px;">TP7 JEE CDI EJB</h1>
    <p style="color:#666; font-size:1rem; margin-bottom:60px;">Jakarta EE 10 - CDI - EJB - JPA - PostgreSQL</p>

    <div style="display:grid; grid-template-columns:repeat(3,1fr); gap:20px;">

        <div style="background:#111; border:1px solid #1a1a1a; border-radius:12px; padding:36px 24px;"
             onmouseover="this.style.borderColor='#e63946';"
             onmouseout="this.style.borderColor='#1a1a1a';">
            <i class="bi bi-people" style="font-size:2.5rem; color:#e63946;"></i>
            <h3 style="color:#fff; margin:16px 0 8px; font-size:1.2rem;">Users</h3>
            <p style="color:#555; font-size:0.9rem; margin-bottom:24px;">Gestion des utilisateurs</p>
            <a href="${pageContext.request.contextPath}/users"
               style="background:#e63946; color:#fff; text-decoration:none; padding:10px 24px; border-radius:8px; font-weight:700; font-size:0.9rem;">
                Acceder
            </a>
        </div>

        <div style="background:#111; border:1px solid #1a1a1a; border-radius:12px; padding:36px 24px;"
             onmouseover="this.style.borderColor='#e63946';"
             onmouseout="this.style.borderColor='#1a1a1a';">
            <i class="bi bi-box-seam" style="font-size:2.5rem; color:#e63946;"></i>
            <h3 style="color:#fff; margin:16px 0 8px; font-size:1.2rem;">Produits</h3>
            <p style="color:#555; font-size:0.9rem; margin-bottom:24px;">Gestion des produits</p>
            <a href="${pageContext.request.contextPath}/produits"
               style="background:#e63946; color:#fff; text-decoration:none; padding:10px 24px; border-radius:8px; font-weight:700; font-size:0.9rem;">
                Acceder
            </a>
        </div>

        <div style="background:#111; border:1px solid #1a1a1a; border-radius:12px; padding:36px 24px;"
             onmouseover="this.style.borderColor='#e63946';"
             onmouseout="this.style.borderColor='#1a1a1a';">
            <i class="bi bi-cart3" style="font-size:2.5rem; color:#e63946;"></i>
            <h3 style="color:#fff; margin:16px 0 8px; font-size:1.2rem;">Achats</h3>
            <p style="color:#555; font-size:0.9rem; margin-bottom:24px;">Gestion des achats</p>
            <a href="${pageContext.request.contextPath}/achats"
               style="background:#e63946; color:#fff; text-decoration:none; padding:10px 24px; border-radius:8px; font-weight:700; font-size:0.9rem;">
                Acceder
            </a>
        </div>

    </div>
</div>

</body>
</html>