<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8"/>
    <title>User</title>
</head>
<body style="background:#0d0d0d; margin:0; font-family:'Segoe UI',sans-serif;">

<%@ include file="../navbar.jsp" %>

<div style="max-width:500px; margin:60px auto; padding:0 24px;">
    <div style="background:#111; border:1px solid #1a1a1a; border-radius:12px; padding:36px; border-top:3px solid #e63946;">
        <h3 style="color:#fff; margin:0 0 6px; font-size:1.4rem; font-weight:800;">
            ${user.id != null ? 'Modifier user' : 'Nouveau user'}
        </h3>
        <div style="width:36px; height:3px; background:#e63946; border-radius:4px; margin-bottom:28px;"></div>

        <form action="${pageContext.request.contextPath}/users" method="post">
            <input type="hidden" name="id" value="${user.id}"/>

            <div style="margin-bottom:20px;">
                <label style="color:#aaa; font-size:0.85rem; font-weight:600; display:block; margin-bottom:8px;">EMAIL</label>
                <input type="email" name="email" value="${user.email}"
                       style="width:100%; background:#0d0d0d; border:1px solid #2a2a2a; color:#fff; padding:12px 14px; border-radius:8px; font-size:0.95rem; box-sizing:border-box; outline:none;"
                       onfocus="this.style.borderColor='#e63946';"
                       onblur="this.style.borderColor='#2a2a2a';"
                       placeholder="exemple@mail.com" required/>
            </div>

            <div style="margin-bottom:28px;">
                <label style="color:#aaa; font-size:0.85rem; font-weight:600; display:block; margin-bottom:8px;">PASSWORD</label>
                <input type="password" name="password" value="${user.password}"
                       style="width:100%; background:#0d0d0d; border:1px solid #2a2a2a; color:#fff; padding:12px 14px; border-radius:8px; font-size:0.95rem; box-sizing:border-box; outline:none;"
                       onfocus="this.style.borderColor='#e63946';"
                       onblur="this.style.borderColor='#2a2a2a';"
                       placeholder="••••••••" required/>
            </div>

            <div style="display:flex; gap:10px;">
                <button type="submit"
                        style="background:#e63946; color:#fff; border:none; padding:12px 28px; border-radius:8px; font-weight:700; cursor:pointer; font-size:0.95rem;">
                    Enregistrer
                </button>
                <a href="${pageContext.request.contextPath}/users"
                   style="background:#1a1a1a; color:#aaa; text-decoration:none; padding:12px 28px; border-radius:8px; font-weight:600; font-size:0.95rem;">
                    Annuler
                </a>
            </div>
        </form>
    </div>
</div>
</body>
</html>