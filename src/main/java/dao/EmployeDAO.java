package dao;

import java.sql.*;
import java.util.*;
import model.Employe;

public class EmployeDAO {

    private String jdbcURL = "jdbc:mysql://127.0.0.1:3306/entreprise";
    private String jdbcUsername = "jee";
    private String jdbcPassword = "1234";

    private static final String INSERT_EMP = "INSERT INTO employe (nom,prenom,poste,salaire) VALUES (?,?,?,?)";

    private static final String SELECT_ALL = "SELECT * FROM employe";

    private static final String SELECT_EMPLOYE_BY_ID = "SELECT id,nom,prenom,poste,salaire FROM employe WHERE id =?";

    private static final String DELETE_EMPLOYE_SQL = "DELETE FROM employe WHERE id = ?;";

    private static final String UPDATE_EMPLOYE_SQL = "UPDATE employe SET nom = ?, prenom = ?, poste = ?, salaire = ? WHERE id = ?;";

    public EmployeDAO() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }

    public void insertEmploye(Employe emp) throws SQLException {
        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(INSERT_EMP)) {
            ps.setString(1, emp.getNom());
            ps.setString(2, emp.getPrenom());
            ps.setString(3, emp.getPoste());
            ps.setDouble(4, emp.getSalaire());
            ps.executeUpdate();
        }
    }

    public List<Employe> selectAllEmployes() {
        List<Employe> employes = new ArrayList<>();
        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(SELECT_ALL)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                String poste = rs.getString("poste");
                double salaire = rs.getDouble("salaire");
                employes.add(new Employe(id, nom, prenom, poste, salaire));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return employes;
    }

    public Employe selectEmploye(int id) {
        Employe employe = null;
        try (Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(SELECT_EMPLOYE_BY_ID)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                String poste = rs.getString("poste");
                double salaire = rs.getDouble("salaire");
                employe = new Employe(id, nom, prenom, poste, salaire);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employe;
    }

    public boolean deleteEmploye(int id) throws SQLException {
        boolean rowDeleted;
        try (Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(DELETE_EMPLOYE_SQL)) {
            statement.setInt(1, id);
            rowDeleted = statement.executeUpdate() > 0;
        }
        return rowDeleted;
    }

    public boolean updateEmploye(Employe employe) throws SQLException {
        boolean rowUpdated;
        try (Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(UPDATE_EMPLOYE_SQL)) {
            statement.setString(1, employe.getNom());
            statement.setString(2, employe.getPrenom());
            statement.setString(3, employe.getPoste());
            statement.setDouble(4, employe.getSalaire());
            statement.setInt(5, employe.getId());
            rowUpdated = statement.executeUpdate() > 0;
        }
        return rowUpdated;
    }
}
