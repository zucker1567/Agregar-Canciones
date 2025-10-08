<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Canciones</title>
    <link rel="stylesheet" href="/css/estilos.css">
</head>
<body>
    <h1>Lista de Canciones</h1>
    <a href="/canciones/formulario/agregar">Agregar cancion</a>
    <table>
        <thead>
            <tr>
                <th>Titulo</th>
                <th>Artista</th>
                <th>Detalle</th>
            </tr>
        </thead>
        <tbody>.
            <c:forEach var="cancion"  items="${listaCancions}" >
                <tr>
                    <td>${cancion.titulo}</td>
                    <td>${cancion.artista}</td>
                    <td>
                        <a href="/canciones/detalle/${cancion.id}">Ver Detalle</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
</body>
</html>