<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<nav style="background:#0a0a0a; border-bottom:2px solid #e63946; padding:14px 0; box-shadow:0 2px 20px rgba(230,57,70,0.3);">
    <div style="max-width:1200px; margin:0 auto; padding:0 24px; display:flex; justify-content:space-between; align-items:center;">
        <a href="${pageContext.request.contextPath}/"
           style="color:#e63946; font-size:1.4rem; font-weight:800; text-decoration:none; letter-spacing:2px;">
            &#9632; TP7 JEE
        </a>
        <div style="display:flex; gap:8px;">
            <a href="${pageContext.request.contextPath}/users"
               style="color:#fff; text-decoration:none; padding:8px 18px; border-radius:6px; font-weight:600; border:1px solid #333; transition:all 0.2s;"
               onmouseover="this.style.background='#e63946'; this.style.borderColor='#e63946';"
               onmouseout="this.style.background='transparent'; this.style.borderColor='#333';">
                Users
            </a>
            <a href="${pageContext.request.contextPath}/produits"
               style="color:#fff; text-decoration:none; padding:8px 18px; border-radius:6px; font-weight:600; border:1px solid #333;"
               onmouseover="this.style.background='#e63946'; this.style.borderColor='#e63946';"
               onmouseout="this.style.background='transparent'; this.style.borderColor='#333';">
                Produits
            </a>
            <a href="${pageContext.request.contextPath}/achats"
               style="color:#fff; text-decoration:none; padding:8px 18px; border-radius:6px; font-weight:600; border:1px solid #333;"
               onmouseover="this.style.background='#e63946'; this.style.borderColor='#e63946';"
               onmouseout="this.style.background='transparent'; this.style.borderColor='#333';">
                Achats
            </a>
        </div>
    </div>
</nav>