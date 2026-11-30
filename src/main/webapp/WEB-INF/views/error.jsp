<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Error</title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/estilos.css'/>">
</head>
<body>
    <div class="container">
        <h1>Ha ocurrido un problema</h1>
        <div class="error-msg">
            <c:out value="${error != null ? error : 'Error inesperado al procesar la solicitud.'}"/>
        </div>
        <div style="text-align: center;">
            <a href="<c:url value='/inicio'/>" class="btn btn-volver">Volver al Menú Principal</a>
        </div>
    </div>
</body>
</html>