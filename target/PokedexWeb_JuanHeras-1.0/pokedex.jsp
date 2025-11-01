<%-- 
    Document   : pokedex
    Created on : Oct 31, 2025, 7:22:02 PM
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
            <h1>Pokemones Registrados</h1>
            <table>
                <thead>
                <th>
                    Numero
                </th>
                <th>
                    Nombre del pokemon
                </th>
                <th>
                    Tipo
                </th>
                <th>
                    Imagen
                </th>
                </thead>
                <c:forEach var="pokemon" items="${pokemones}">
                    <tr>
                        <td>
                            <c:out value="${pokemon.numero}"/>
                        </td>
                        <td>
                            <c:out value="${pokemon.nombre}"/>
                        </td>
                        <td>
                            <c:out value="${pokemon.tipo}"/>
                        </td>
                        <td>
                            <img src="${pokemon.urlImagen}" width="100">
                        </td>
                    </tr>
                    
                </c:forEach>

            </table>
            
            <a href="index.jsp">Registrar otro pokemon</a>
        </div>
    </body>
</html>
