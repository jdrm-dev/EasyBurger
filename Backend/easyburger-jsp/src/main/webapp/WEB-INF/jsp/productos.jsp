<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>EasyBurger - Productos (JPA + JSP)</title>
</head>
<body>
    <h2>Gestión de Productos (JPA + JSP)</h2>

    <form action="${pageContext.request.contextPath}/productos/guardar" method="post">
        <input type="hidden" name="idProducto" value="${producto.idProducto}" />
        <input type="text" name="codigo" value="${producto.codigo}" placeholder="Código (ej. PROD-01)" required />
        <input type="text" name="nombreProducto" value="${producto.nombreProducto}" placeholder="Nombre del producto" required />
        <input type="text" name="descripcion" value="${producto.descripcion}" placeholder="Descripción" required />
        <input type="number" step="0.01" name="precio" value="${producto.precio}" placeholder="Precio" required />
        <select name="categoria">
            <option value="Hamburguesas" ${producto.categoria == 'Hamburguesas' ? 'selected' : ''}>Hamburguesas</option>
            <option value="Bebidas" ${producto.categoria == 'Bebidas' ? 'selected' : ''}>Bebidas</option>
            <option value="Adiciones" ${producto.categoria == 'Adiciones' ? 'selected' : ''}>Adiciones</option>
            <option value="Combos" ${producto.categoria == 'Combos' ? 'selected' : ''}>Combos</option>
            <option value="Postres" ${producto.categoria == 'Postres' ? 'selected' : ''}>Postres</option>
        </select>
        <button type="submit">Guardar</button>
        <c:if test="${not empty producto.idProducto}">
            <a href="${pageContext.request.contextPath}/productos">Cancelar</a>
        </c:if>
    </form>

    <table border="1" cellpadding="6" style="margin-top: 16px;">
        <thead>
            <tr>
                <th>ID</th>
                <th>Código</th>
                <th>Nombre</th>
                <th>Descripción</th>
                <th>Precio</th>
                <th>Categoría</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="p" items="${productos}">
                <tr>
                    <td>${p.idProducto}</td>
                    <td>${p.codigo}</td>
                    <td>${p.nombreProducto}</td>
                    <td>${p.descripcion}</td>
                    <td>${p.precio}</td>
                    <td>${p.categoria}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/productos/editar/${p.idProducto}">Editar</a>
                        <a href="${pageContext.request.contextPath}/productos/eliminar/${p.idProducto}"
                           onclick="return confirm('¿Eliminar este producto?');">Eliminar</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>