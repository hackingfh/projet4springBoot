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
<script type="text/javascript"
src="webjars/bootstrap/4.3.1/js/bootstrap.min.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Modifier un Voiture</title>
</head>
<body>
<div class="container">
<div class="card-body">
<form action="updateVoiture" method="post">
<div class="form-group">
<label class="control-label">ID Voiture :</label>
<input type="text" name="idVoiture" value="${voiture.idVoiture}"
readonly class="form-control"/>
</div>
<div class="form-group">
<label class="control-label">Modèle :</label>
<input type="text" name="modeleVoiture" value="${voiture.modeleVoiture}"
class="form-control"/>
</div>
<div class="form-group">
<label class="control-label">Prix Voiture :</label>
<input type="text" name="prixVoiture" value="${voiture.prixVoiture}"
class="form-control"/>
</div>
<div class="form-group">
<label class="control-label"> Date de mise en circulation :</label>
<fmt:formatDate pattern="yyyy-MM-dd" value="${voiture.dateMiseEnCirculation}"
var="formatDate" />
<input type="date" name="date" value="${formatDate}" class="formcontrol"/>
</div>
<div>
<button type="submit" class="btn btn-primary">Modifier</button>
</div>
</form>
</div>
<br/>
<br/>
<a href="ListeVoitures">Liste Voitures</a>
</div>
</body>
</html>