<%@include file="../header.jsp" %>
<%@page import="java.util.*, sn.diti4_2026_jee.entity.Personne" %>
<%@ page import="sn.diti4_2026_jee.dto.PersonneDTO" %>

<%
    PersonneDTO p = (PersonneDTO) request.getAttribute("personne");
%>
<div class="container">
    <form action="?action=editPersonne" method="post">


        <input type="text" name="id" id="" value="<%=  p.getId()  %>" hidden >
        <label for="">Nom</label>
        <input type="text" name="nom" id="" class ="form-control" value="<%=  p.getLastName()  %>  ">
        <label for="">Prenom</label>
        <input type="text" name="prenom" id="" class ="form-control" value="<%=  p.getFirstName()  %>  ">
        <label for="">Age</label>
        <input type="text" name="age" id="" class ="form-control" value="<%=  p.getAge()  %>  ">
        <br>
        <button type="submit" class="btn btn-success">Update</button>
    </form>
</div>

