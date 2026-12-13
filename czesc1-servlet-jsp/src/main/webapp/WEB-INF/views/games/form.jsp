<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<c:choose>
    <c:when test="${empty game}">
        <h2>Dodaj grę</h2>
        <c:url var="action" value="/games/add"/>
    </c:when>
    <c:otherwise>
        <h2>Edytuj grę</h2>
        <c:url var="action" value="/games/edit"/>
    </c:otherwise>
</c:choose>

<form method="post" action="${action}">
    <c:if test="${not empty game}">
        <input type="hidden" name="id" value="${game.id}">
    </c:if>

    <label>Tytuł
        <input name="title" value="<c:out value='${not empty param.title ? param.title : game.title}'/>"/>
    </label>
    <c:if test="${not empty errors.title}"><span class="error">${errors.title}</span></c:if>

    <c:set var="selectedStudio" value="${not empty param.studioId ? param.studioId : game.studio.id}"/>
    <label>Studio
        <select name="studioId">
            <option value="">-- wybierz --</option>
            <c:forEach items="${studios}" var="s">
                <option value="${s.id}" ${selectedStudio == s.id ? 'selected' : ''}>
                    <c:out value="${s.name}"/>
                </option>
            </c:forEach>
        </select>
    </label>
    <c:if test="${not empty errors.studioId}"><span class="error">${errors.studioId}</span></c:if>

    <label>Rok wydania
        <input name="year" value="<c:out value='${not empty param.year ? param.year : game.year}'/>"/>
    </label>
    <c:if test="${not empty errors.year}"><span class="error">${errors.year}</span></c:if>

    <label>
        <input type="checkbox" name="available" ${empty game or game.available ? 'checked' : ''}>
        Dostępna
    </label>

    <button type="submit">Zapisz</button>
    <a href="<c:url value='/games'/>">Anuluj</a>
</form>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>