<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%-- Página de inicio: redirige al listado de pacientes que atiende el servlet --%>
<%
    response.sendRedirect(request.getContextPath() + "/pacientes");
%>
