<%@ include file="/WEB-INF/includes/encabezado.jspf" %>

<c:set var="esEdicion" value="${paciente.idPaciente > 0}"/>

<section class="lm-titulo-seccion">
    <h1>${esEdicion ? 'Editar paciente' : 'Registrar paciente'}</h1>
    <a href="${pageContext.request.contextPath}/pacientes">Volver a la lista</a>
</section>

<c:if test="${not empty errores}">
    <div class="lm-alerta lm-alerta-error">
        <p>Revisa estos datos:</p>
        <ul>
            <c:forEach var="error" items="${errores}">
                <li><c:out value="${error}"/></li>
            </c:forEach>
        </ul>
    </div>
</c:if>

<%-- Registro y edición con método POST: los datos viajan en el cuerpo de la petición --%>
<form class="lm-formulario" action="${pageContext.request.contextPath}/pacientes" method="post">
    <input type="hidden" name="accion" value="guardar">
    <input type="hidden" name="idPaciente" value="${paciente.idPaciente}">

    <div class="lm-campo">
        <label for="numeroDocumento">Número de documento</label>
        <input type="text" id="numeroDocumento" name="numeroDocumento" required
               value="<c:out value='${paciente.numeroDocumento}'/>">
    </div>
    <div class="lm-campo">
        <label for="nombres">Nombres</label>
        <input type="text" id="nombres" name="nombres" required maxlength="60"
               value="<c:out value='${paciente.nombres}'/>">
    </div>
    <div class="lm-campo">
        <label for="apellidos">Apellidos</label>
        <input type="text" id="apellidos" name="apellidos" required maxlength="60"
               value="<c:out value='${paciente.apellidos}'/>">
    </div>
    <div class="lm-campo">
        <label for="fechaNacimiento">Fecha de nacimiento</label>
        <input type="date" id="fechaNacimiento" name="fechaNacimiento" required
               value="${paciente.fechaNacimiento}">
    </div>
    <div class="lm-campo">
        <label for="telefono">Teléfono</label>
        <input type="tel" id="telefono" name="telefono" required maxlength="15"
               value="<c:out value='${paciente.telefono}'/>">
    </div>
    <div class="lm-campo">
        <label for="correo">Correo</label>
        <input type="email" id="correo" name="correo" required maxlength="100"
               value="<c:out value='${paciente.correo}'/>">
    </div>
    <div class="lm-campo">
        <label for="tipoPiel">Tipo de piel</label>
        <select id="tipoPiel" name="tipoPiel" required>
            <option value="">Selecciona una opción</option>
            <c:forEach var="tipo" items="${tiposPiel}">
                <option value="${tipo}" ${tipo == paciente.tipoPiel ? 'selected' : ''}>${tipo}</option>
            </c:forEach>
        </select>
    </div>
    <div class="lm-campo lm-campo-check">
        <input type="checkbox" id="tieneAlergias" name="tieneAlergias" ${paciente.tieneAlergias ? 'checked' : ''}>
        <label for="tieneAlergias">El paciente tiene alergias</label>
    </div>

    <button type="submit" class="lm-boton">${esEdicion ? 'Guardar cambios' : 'Registrar'}</button>
</form>

<%@ include file="/WEB-INF/includes/pie.jspf" %>
