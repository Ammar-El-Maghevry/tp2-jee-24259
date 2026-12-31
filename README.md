# Gestion des employés avec Jakarta EE

Une application web pour ajouter, modifier, lister et supprimer des employés. Elle suit le modèle MVC avec des servlets, des pages JSP et JDBC. TP2 du module JEE à SupNum.

## Fonctionnement

```mermaid
flowchart LR
    N[Navigateur] --> S[EmployeServlet]
    S --> D[EmployeDAO]
    D --> M[(MySQL)]
    S --> J[Pages JSP]
    J --> N
```

| Élément | Fichier |
|---|---|
| Contrôleur | [`EmployeServlet.java`](src/main/java/servlet/EmployeServlet.java) |
| Accès aux données | [`EmployeDAO.java`](src/main/java/dao/EmployeDAO.java), avec des requêtes préparées |
| Modèle | [`Employe.java`](src/main/java/model/Employe.java) |
| Vues | [`employe-list.jsp`](src/main/webapp/employe-list.jsp) et [`employe-form.jsp`](src/main/webapp/employe-form.jsp) |

## Préparer la base de données

Dans MySQL :

```sql
CREATE DATABASE entreprise;
USE entreprise;

CREATE TABLE employe (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nom VARCHAR(100) NOT NULL,
  prenom VARCHAR(100) NOT NULL,
  poste VARCHAR(100),
  salaire DOUBLE
);
```

Adapter ensuite l'adresse, l'utilisateur et le mot de passe au début de `EmployeDAO.java`.

## Lancer l'application

1. Importer le projet dans Eclipse (édition Enterprise).
2. Ajouter un serveur Tomcat 10.0. Une copie est fournie dans [`apache-tomcat-10.0.27`](apache-tomcat-10.0.27).
3. Copier le pilote MySQL et JSTL dans `src/main/webapp/WEB-INF/lib`. Ils sont fournis dans [ce dossier](apache-tomcat-10.0.27/webapps/GestionEmploye/WEB-INF/lib).
4. Choisir **Run As**, puis **Run on Server**.

Technologies : Java, Jakarta Servlet, JSP, JDBC, MySQL, Tomcat 10.

---

Réalisé par [Ammar El Maghevry](https://ammar-el-maghevry.vercel.app).
