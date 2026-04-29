<%-- 
    Document   : index
    Created on : 28 abr 2026, 8:00:38 p.m.
    Author     : dagd0
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="dao.EmpleadoDAO"%>
<%@page import="model.Empleado"%>
<%@page import="java.util.List"%>

<%

    EmpleadoDAO dao = new EmpleadoDAO();

    List<Empleado> lista = dao.getAllEmpleados();

%>

<!DOCTYPE html>

<html>

<head>

    <title>Calcular Aguinaldo</title>

</head>

<body>

    <h1>Calcular Aguinaldo</h1>

    <form action="resultado.jsp" method="post">

        <label>Empleado:</label>

        <select name="idEmpleado">

            <% for(Empleado emp : lista){ %>

                <option value="<%=emp.getIdEmpleado()%>">

                    <%=emp.getNombre()%>
                    <%=emp.getApellido()%>

                </option>

            <% } %>

        </select>

        <br><br>

        <label>Año:</label>

        <input type="number"
               name="anio"
               value="2025">

        <br><br>

        <input type="submit"
               value="Calcular">

    </form>

</body>

</html>