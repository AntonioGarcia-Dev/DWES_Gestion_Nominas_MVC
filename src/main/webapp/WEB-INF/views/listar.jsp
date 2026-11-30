<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Listado de Empleados</title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/estilos.css'/>">
</head>
<body>
    <div class="container">
        <h2>Plantilla de Empleados</h2>
        <table>
            <thead>
                <tr>
                    <th>DNI</th>
                    <th>Nombre</th>
                    <th>Sexo</th>
                    <th>Categoría</th>
                    <th>Años Trabajados</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="emp" items="${empleados}">
                    <tr>
                        <td><c:out value="${emp.dni}"/></td>
                        <td><c:out value="${emp.nombre}"/></td>
                        <td><c:out value="${emp.sexo}"/></td>
                        <td><c:out value="${emp.categoria}"/></td>
                        <td><c:out value="${emp.anyos}"/></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <div style="text-align: center;">
            <a href="<c:url value='/inicio'/>" class="btn btn-volver">Volver al Menú Principal</a>
        </div>
    </div>
</body>
</html>