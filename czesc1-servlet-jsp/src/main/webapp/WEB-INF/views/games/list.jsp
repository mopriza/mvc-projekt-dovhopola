<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>

<h2>Lista gier</h2>

<c:url var="listUrl" value="/games"/>
<form method="get" action="${listUrl}">
  <input name="q" value="<c:out value='${param.q}'/>" placeholder="Tytuł lub studio"/>
  <button type="submit">Szukaj</button>
</form>

<c:if test="${empty games}">
  <p>Brak gier spełniających kryteria.</p>
</c:if>

<c:if test="${not empty games}">
  <table>
    <tr>
      <th>#</th>
      <th>Tytuł</th>
      <th>Studio</th>
      <th>Rok</th>
      <th>Status</th>
      <th>Akcje</th>
    </tr>
    <c:forEach items="${games}" var="game" varStatus="st">
      <c:url var="detailsUrl" value="/games/details">
        <c:param name="id" value="${game.id}"/>
      </c:url>
      <c:url var="editUrl" value="/games/edit">
        <c:param name="id" value="${game.id}"/>
      </c:url>
      <tr>
        <td>${st.count}</td>
        <td><c:out value="${game.title}"/></td>
        <td><c:out value="${game.studio.name}"/></td>
        <td><c:out value="${game.year}"/></td>
        <td>
          <c:choose>
            <c:when test="${game.available}"><span class="ok">dostępna</span></c:when>
            <c:otherwise><span class="no">niedostępna</span></c:otherwise>
          </c:choose>
        </td>
        <td>
          <a href="${detailsUrl}">Szczegóły</a>
          <a href="${editUrl}">Edytuj</a>
          <form method="post" action="<c:url value='/games/delete'/>" class="inline"
                onsubmit="return confirm('Usunąć grę?')">
            <input type="hidden" name="id" value="${game.id}">
            <button type="submit">Usuń</button>
          </form>
        </td>
      </tr>
    </c:forEach>
  </table>
</c:if>

<p><a href="<c:url value='/games/add'/>">Dodaj grę</a></p>

<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>