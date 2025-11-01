<%-- 
    Document   : index
    Created on : Oct 31, 2025, 7:14:00 PM
    Author     : juanpheras
--%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Pokedex</title>
        <link rel="stylesheet" href="styles.css">
    </head>
    <body>
        <div class='container'>
            <h1>Registra tu pokemon</h1>

            <form action="pokedex" method="POST">
                <input name="numero" type="number"/>
                <input name="nombre" type="text"/>
                <input name="tipo" type="text"/>
                <input name="urlImagen" type="text"/>

                <input name="registrar" value="Registrar"type="submit"/>
            </form>

            <c:if test="${error != null}">
                <span> <c:out value="${error}"/></span>
            </c:if>
        </div>
    </body>
</html>
