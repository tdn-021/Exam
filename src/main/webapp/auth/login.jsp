<%@page contentType="text/html; charset=UTF-8" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>

<form action="LoginExecute.action" method="post">
<p>ログイン名<input type="text" name="id"></p>
<p>パスワード<input type="password" name="password"></p>
<p><input type="submit" value="ログイン"></p>
</form>
<c:if test="${not empty message}">
   <p>ログイン名またはパスワードが違います。</p>
</c:if>

