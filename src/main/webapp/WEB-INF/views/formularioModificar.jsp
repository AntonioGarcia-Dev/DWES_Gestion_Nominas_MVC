<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Actualizar Empleado</title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/estilos.css'/>">
    <style>
        .field-error { color: #dc3545; font-size: 0.9em; font-weight: bold; display: block; margin-top: 5px; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Actualizar Datos de: <c:out value="${empleadoForm.nombre}"/></h2>
        <c:url var="urlActualizar" value="/empleados/modificar/actualizar"/>
        <form:form action="${urlActualizar}" method="post" modelAttribute="empleadoForm">
            <form:hidden path="dni"/>

            <div class="form-group">
                <label>DNI (No modificable):</label>
                <input type="text" value="${empleadoForm.dni}" disabled>
            </div>
            <div class="form-group">
                <label>Nombre (No modificable):</label>
                <input type="text" value="${empleadoForm.nombre}" disabled>
            </div>
            <div class="form-group">
                <label>Sexo (No modificable):</label>
                <input type="text" value="${empleadoForm.sexo}" disabled>
            </div>

            <div class="form-group">
                <label for="categoria">Categoría (1-10):</label>
                <form:input path="categoria" id="categoria" type="number"/>
                <form:errors path="categoria" cssClass="field-error"/>
            </div>
            <div class="form-group">
                <label for="anyos">Años Trabajados:</label>
                <form:input path="anyos" id="anyos" type="number"/>
                <form:errors path="anyos" cssClass="field-error"/>
            </div>

            <div style="text-align: center; margin-top: 20px;">
                <button type="submit" class="btn" style="display: inline-block; width: auto; padding: 10px 30px; background-color: #28a745;">Guardar Cambios</button>
            </div>
        </form:form>
        <div style="text-align: center;">
            <a href="<c:url value='/empleados/modificar'/>" class="btn btn-volver" style="margin-right: 15px;">Buscar Otro</a>
            <a href="<c:url value='/inicio'/>" class="btn btn-volver">Volver al Menú Principal</a>
        </div>
    </div>
</body>
</html>