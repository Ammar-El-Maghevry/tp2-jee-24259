<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
        <!DOCTYPE html>
        <html>

        <head>
            <meta charset="UTF-8">
            <title>Gérer l'Employé</title>
            <style>
                body {
                    font-family: Arial, sans-serif;
                    margin: 20px;
                }

                .form-container {
                    width: 400px;
                    padding: 20px;
                    border: 1px solid #ccc;
                    background-color: #f9f9f9;
                }

                .form-group {
                    margin-bottom: 15px;
                }

                .form-group label {
                    display: block;
                    margin-bottom: 5px;
                    font-weight: bold;
                }

                .form-group input {
                    width: 100%;
                    padding: 8px;
                    box-sizing: border-box;
                }

                input[type="submit"] {
                    padding: 10px 15px;
                    background-color: #4CAF50;
                    color: white;
                    border: none;
                    cursor: pointer;
                    border-radius: 4px;
                }

                input[type="submit"]:hover {
                    background-color: #45a049;
                }

                a {
                    margin-top: 15px;
                    display: inline-block;
                    text-decoration: none;
                    color: #2196F3;
                }
            </style>
        </head>

        <body>
            <div class="form-container">
                <h2>
                    <c:if test="${employe != null}">Modifier l'Employé</c:if>
                    <c:if test="${employe == null}">Ajouter un Employé</c:if>
                </h2>

                <form
                    action="<c:if test='${employe != null}'>update</c:if><c:if test='${employe == null}'>insert</c:if>"
                    method="post">
                    <c:if test="${employe != null}">
                        <input type="hidden" name="id" value="<c:out value='${employe.id}' />" />
                    </c:if>

                    <div class="form-group">
                        <label>Nom :</label>
                        <input type="text" name="nom" required="required" value="<c:out value='${employe.nom}' />" />
                    </div>

                    <div class="form-group">
                        <label>Prenom :</label>
                        <input type="text" name="prenom" required="required"
                            value="<c:out value='${employe.prenom}' />" />
                    </div>

                    <div class="form-group">
                        <label>Poste :</label>
                        <input type="text" name="poste" required="required"
                            value="<c:out value='${employe.poste}' />" />
                    </div>

                    <div class="form-group">
                        <label>Salaire :</label>
                        <input type="text" name="salaire" required="required"
                            value="<c:out value='${employe.salaire}' />" />
                    </div>

                    <input type="submit" value="Enregistrer">
                </form>
                <a href="list">Retour à la liste</a>
            </div>
        </body>

        </html>