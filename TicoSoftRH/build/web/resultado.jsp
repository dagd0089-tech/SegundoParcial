<%-- 
    Document   : resultado
    Created on : 28 abr 2026, 7:56:38 p.m.
    Author     : dagd0
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="dao.AguinaldoDAO"%>
<%@page import="dao.CalculoAguinaldo"%>
<%@page import="java.util.List"%>

<%
    
    int idEmpleado = Integer.parseInt(request.getParameter("idEmpleado"));

    int anio = Integer.parseInt(request.getParameter("anio"));

    AguinaldoDAO dao = new AguinaldoDAO();

    List<Double> salarios = dao.getSalarios(idEmpleado, anio);

    CalculoAguinaldo calc = new CalculoAguinaldo();

    double aguinaldo = calc.promedio(salarios);

%>

<!DOCTYPE html>

<html>
    
<head>
    
    <title>Resultado Aguinaldo</title>
    
</head>

<body>

    <h1>Resultado Aguinaldo</h1>

    <h3>Salarios Encontrados</h3>

    <%
        
        if (salarios == null || salarios.isEmpty()) {
            
    %>

        <p>No existen salarios registrados.</p>

    <%
        
        } else {

            for (Double salario : salarios) {
                
    %>

        <p>
            ₡ <%= salario %>
        </p>

    <%
            
            }
        }
        
    %>

    <hr>

    <h2>
        Aguinaldo Calculado:
        ₡ <%= aguinaldo %>
    </h2>

    <br>

    <a href="index.jsp">
        Volver
    </a>

</body>

</html>