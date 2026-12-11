<%@ include file="/WEB-INF/includes/encabezado.jspf" %>

<section class="lm-titulo-seccion">
    <h1>No fue posible completar la operación</h1>
</section>

<p class="lm-alerta lm-alerta-error">
    Hubo un problema con la base de datos. Verifica que MySQL esté encendido y que la base
    de datos <strong>lumieresoft</strong> exista.
</p>
<p class="lm-detalle">Detalle técnico: <c:out value="${detalleError}"/></p>
<a class="lm-boton" href="${pageContext.request.contextPath}/pacientes">Intentar de nuevo</a>

<%@ include file="/WEB-INF/includes/pie.jspf" %>
