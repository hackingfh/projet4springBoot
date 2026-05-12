<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<link rel="stylesheet" type="text/css" href="webjars/bootstrap/4.3.1/css/bootstrap.min.css" />
<c:url value="/css/main.css" var="jstlCss" />
<link href="${jstlCss}" rel="stylesheet" />
<script type="text/javascript" src="webjars/bootstrap/4.3.1/js/bootstrap.min.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Liste Voitures</title>
</head>
<body>
<div class="container">
<div class="card">
<div class="card-header">
Liste des Voitures
</div>
<div class="card-body">
<table class="table table-striped">
<tr>
<th>ID</th><th>Modèle</th><th>Prix</th><th>Date de Mise en Circulation</th><th>Suppression</th><th>Edition</th>
</tr>
<c:forEach items="${voitures}" var="p">
<tr>
<td>${p.idVoiture }</td>
<td>${p.modeleVoiture }</td>
<td>${p.prixVoiture }</td>
<td><fmt:formatDate pattern="dd/MM/yyyy"
value="${p.dateMiseEnCirculation}" /></td>
<td><a onclick="return confirm('Etes-vous sûr ?')"
href="supprimerVoiture?id=${p.idVoiture }">Supprimer</a></td>
<td><a href="modifierVoiture?id=${p.idVoiture }">Edit</a></td>
</tr>
</c:forEach>
</table>
<div class="mt-3">
    <a href="showCreate" class="btn btn-primary">Ajouter une Voiture</a>
</div>
</div>
</div>
</div>
</body>
</html>