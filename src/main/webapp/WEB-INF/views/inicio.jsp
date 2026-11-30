<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gestión de Nóminas</title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/estilos.css'/>">
</head>
<body>
    <div class="container">
        <h1>Sistema de Gestión de Nóminas</h1>
        <h2>Menú Principal</h2>

        <div class="menu">
            <a href="<c:url value='/empleados'/>" class="btn">1. Mostrar todos los empleados</a>
            <a href="<c:url value='/empleados/salario'/>" class="btn">2. Mostrar salario de un empleado</a>
            <a href="<c:url value='/empleados/modificar'/>" class="btn">3. Modificar datos de un empleado</a>
        </div>
    </div>
</body>
</html>