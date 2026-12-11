<%@ include file="/WEB-INF/includes/encabezado.jspf" %>

<section class="lm-titulo-seccion">
    <h1>Pacientes</h1>
    <a class="lm-boton" href="${pageContext.request.contextPath}/pacientes?accion=nuevo">+ Registrar paciente</a>
</section>

<%-- Mensaje después de guardar, actualizar o eliminar --%>
<c:if test="${not empty param.mensaje}">
    <c:choose>
        <c:when test="${param.mensaje == 'creado'}">
            <p class="lm-alerta lm-alerta-exito">El paciente se registró correctamente.</p>
        </c:when>
        <c:when test="${param.mensaje == 'actualizado'}">
            <p class="lm-alerta lm-alerta-exito">Los datos del paciente se actualizaron.</p>
        </c:when>
        <c:when test="${param.mensaje == 'eliminado'}">
            <p class="lm-alerta lm-alerta-exito">El paciente se eliminó.</p>
        </c:when>
        <c:otherwise>
            <p class="lm-alerta lm-alerta-error">No se encontró el paciente.</p>
        </c:otherwise>
    </c:choose>
</c:if>

<%-- Búsqueda con método GET: el documento queda visible en la URL --%>
<form class="lm-busqueda" action="${pageContext.request.contextPath}/pacientes" method="get">
    <label for="documento">Buscar por documento</label>
    <input type="text" id="documento" name="documento" value="<c:out value='${param.documento}'/>"
           placeholder="Ej: 1012345678">
    <button type="submit" class="lm-boton">Buscar</button>
    <c:if test="${not empty param.documento}">
        <a href="${pageContext.request.contextPath}/pacientes">Ver todos</a>
    </c:if>
</form>

<c:choose>
    <c:when test="${empty pacientes}">
        <p class="lm-vacio">No hay pacientes para mostrar.</p>
    </c:when>
    <c:otherwise>
        <table class="lm-tabla">
            <thead>
            <tr>
                <th>Documento</th>
                <th>Nombre</th>
                <th>Edad</th>
                <th>Teléfono</th>
                <th>Correo</th>
                <th>Tipo de piel</th>
                <th>Alergias</th>
                <th>Acciones</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="paciente" items="${pacientes}">
                <tr>
                    <td><c:out value="${paciente.numeroDocumento}"/></td>
                    <td><c:out value="${paciente.nombres} ${paciente.apellidos}"/></td>
                    <td>${paciente.calcularEdad()}</td>
                    <td><c:out value="${paciente.telefono}"/></td>
                    <td><c:out value="${paciente.correo}"/></td>
                    <td><c:out value="${paciente.tipoPiel}"/></td>
                    <td>${paciente.tieneAlergias ? 'Sí' : 'No'}</td>
                    <td class="lm-acciones">
                        <a href="${pageContext.request.contextPath}/pacientes?accion=editar&id=${paciente.idPaciente}">Editar</a>
                        <%-- Eliminar con método POST porque cambia datos --%>
                        <form action="${pageContext.request.contextPath}/pacientes" method="post"
                              onsubmit="return confirm('¿Seguro que deseas eliminar este paciente?');">
                            <input type="hidden" name="accion" value="eliminar">
                            <input type="hidden" name="idPaciente" value="${paciente.idPaciente}">
                            <button type="submit" class="lm-boton-enlace">Eliminar</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
        <p class="lm-total">Total: ${pacientes.size()} paciente(s)</p>
    </c:otherwise>
</c:choose>

<%@ include file="/WEB-INF/includes/pie.jspf" %>
