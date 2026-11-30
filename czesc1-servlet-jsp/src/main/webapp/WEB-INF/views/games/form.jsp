<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<h2>Dodaj grę</h2>
<form method="post" action="${pageContext.request.contextPath}/games/add">
    <label>Tytuł gry
        <input name="title" value="${param.title}">
    </label>
    <span class="error">${errors.title}</span>

    <label>Producent / Studio
        <select name="studioId">
            <option value="">-- wybierz studio --</option>
            <c:forEach items="${studios}" var="s">
                <option value="${s.id}" ${param.studioId == s.id ? 'selected' : ''}>${s.name}</option>
            </c:forEach>
        </select>
    </label>
    <span class="error">${errors.studioId}</span>

    <label>Rok wydania
        <input name="year" value="${param.year}">
    </label>
    <span class="error">${errors.year}</span>

    <button type="submit">Zapisz</button>
</form>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>