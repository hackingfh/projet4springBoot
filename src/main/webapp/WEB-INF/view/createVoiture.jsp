<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<link rel="stylesheet" type="text/css" href="webjars/bootstrap/4.3.1/css/bootstrap.min.css" />
<c:url value="/css/main.css" var="jstlCss" />
<link href="${jstlCss}" rel="stylesheet" />
<script type="text/javascript"
src="webjars/bootstrap/4.3.1/js/bootstrap.min.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Ajouter Voiture</title>
</head>
<body>
<div class="container">
<div class="card-body">
<form action="saveVoiture" method="post">
<div class="form-group">
<label class="control-label">Modèle :</label>
<input type="text" name="modeleVoiture" class="form-control"/>
</div>
<div class="form-group">
<label class="control-label">Prix Voiture :</label>
<input type="text" name="prixVoiture" class="form-control"/>
</div>
<div class="form-group">
<label class="control-label">Date de mise en circulation :</label>
<input type="date" name="date" class="form-control"/>
</div>
<div>
<button type="submit" class="btn btn-primary">Ajouter</button>
</div>
</form>
</div>
${msg}
<br/>
<br/>
<a href="ListeVoitures">Liste Voitures</a>
</div>
</body>
</html>