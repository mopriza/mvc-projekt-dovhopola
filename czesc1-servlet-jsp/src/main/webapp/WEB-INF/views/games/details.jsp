<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<h2>${game.title}</h2>
<p>Producent / Studio: <strong>${game.studio.name}</strong></p>
<p>Rok wydania: <strong>${game.year}</strong></p>
<p>Status: <strong>${game.available ? 'dostępna w katalogu' : 'niedostępna'}</strong></p>
<p><a href="${pageContext.request.contextPath}/games">← Powrót do listy gier</a></p>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>