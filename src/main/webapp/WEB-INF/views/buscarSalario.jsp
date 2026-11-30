<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Buscar Salario</title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/estilos.css'/>">
</head>
<body>
    <div class="container">
        <h2>Consultar Salario de Empleado</h2>
        <form action="<c:url value='/empleados/salario'/>" method="post">
            <div class="form-group">
                <label for="dni">Introduce el DNI del empleado:</label>
                <input type="text" id="dni" name="dni" required placeholder="Ej: 32000031R">
            </div>
            <div style="text-align: center; margin-top: 20px;">
                <button type="submit" class="btn" style="display: inline-block; width: auto; padding: 10px 30px;">Consultar Salario</button>
            </div>
        </form>
        <div style="text-align: center;">
            <a href="<c:url value='/inicio'/>" class="btn btn-volver">Volver al Menú Principal</a>
        </div>
    </div>
</body>
</html>