<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
        <!DOCTYPE html>
        <html>

        <head>
            <meta charset="UTF-8">
            <title>Liste des Employés</title>
            <style>
                body {
                    font-family: Arial, sans-serif;
                    margin: 20px;
                }

                table {
                    border-collapse: collapse;
                    width: 100%;
                    margin-top: 20px;
                }

                th,
                td {
                    border: 1px solid #ddd;
                    padding: 12px;
                    text-align: left;
                }

                th {
                    background-color: #f2f2f2;
                }

                .btn {
                    padding: 8px 12px;
                    text-decoration: none;
                    color: white;
                    border-radius: 4px;
                    display: inline-block;
                }

                .btn-add {
                    background-color: #4CAF50;
                    margin-bottom: 20px;
                    font-weight: bold;
                }

                .btn-edit {
                    background-color: #2196F3;
                    margin-right: 5px;
                }

                .btn-delete {
                    background-color: #f44336;
                }

                .action-cell {
                    white-space: nowrap;
                }
            </style>
        </head>

        <body>
            <h2>Liste des Employés</h2>
            <a href="new" class="btn btn-add">+ Ajouter un Employé</a>

            <table>
                <tr>
                    <th>ID</th>
                    <th>Nom</th>
                    <th>Prénom</th>
                    <th>Poste</th>
                    <th>Salaire</th>
                    <th>Actions</th>
                </tr>
                <c:forEach var="emp" items="${employes}">
                    <tr>
                        <td>
                            <c:out value="${emp.id}" />
                        </td>
                        <td>
                            <c:out value="${emp.nom}" />
                        </td>
                        <td>
                            <c:out value="${emp.prenom}" />
                        </td>
                        <td>
                            <c:out value="${emp.poste}" />
                        </td>
                        <td>
                            <c:out value="${emp.salaire}" /> MAD
                        </td>
                        <td class="action-cell">
                            <a href="edit?id=<c:out value='${emp.id}' />" class="btn btn-edit">Modifier</a>
                            <a href="delete?id=<c:out value='${emp.id}' />" class="btn btn-delete"
                                onclick="return confirm('Êtes-vous sûr de vouloir supprimer cet employé ?');">Supprimer</a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </body>

        </html>