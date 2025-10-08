<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!-- PREFIJO NECESARIO PARA ENLZAR EL FOMULARIO CON EL MODELO DE DOMINIO EN LA CLASE DE MODELO DE DOMINIO -->
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Nueva Canciones</title>
</head>
<body>
    <h1>Nueva cancion</h1>
    <a href="/canciones">Ver Canciones</a>
    <form:form action="/canciones/procesa/agregar" method="post" modelAttribute="nuevaCancion">
        <div>
            <form:label path="titulo">
                Titulo:
            </form:label>
            <form:input path="titulo" type="text" />
            <form:errors path="titulo"/>
        </div>
        <div>
            <form:label path="artista">
                Artista:
            </form:label>
            <form:input path="artista" type="text" />
            <form:errors path="artista"/>
        </div>
        <div>
            <form:label path="album">
                Album:
            </form:label>
            <form:input path="album" type="text" />
            <form:errors path="album"/>
        </div>
        <div>
            <form:label path="genero">
                Genero:
            </form:label>
            <form:input path="genero" type="text" />
            <form:errors path="genero"/>
        </div>
        <div>
            <form:label path="idioma">
                Idioma:
            </form:label>
            <form:input path="idioma" type="text" />
            <form:errors path="idioma"/>
        </div>
        <div>
            <form:label path="anio">
                Año:
            </form:label>
            <form:input path="anio" type="date" />
            <form:errors path="anio"/>
        </div>
        <button>
            Agregar
        </button>
    </form:form>
</body>
</html>