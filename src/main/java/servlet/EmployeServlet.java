package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.EmployeDAO;
import model.Employe;

@WebServlet("/")
public class EmployeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeDAO employeDAO;

    public void init() {
        employeDAO = new EmployeDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getServletPath();

        try {
            switch (action) {
                case "/new":
                    showNewForm(request, response);
                    break;
                case "/insert":
                    insertEmploye(request, response);
                    break;
                case "/delete":
                    deleteEmploye(request, response);
                    break;
                case "/edit":
                    showEditForm(request, response);
                    break;
                case "/update":
                    updateEmploye(request, response);
                    break;
                case "/EmployeServlet": // Action is mapped here on the original form
                    if ("POST".equalsIgnoreCase(request.getMethod())) {
                        insertEmploye(request, response);
                    } else {
                        listEmployes(request, response);
                    }
                    break;
                default:
                    listEmployes(request, response);
                    break;
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void listEmployes(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        List<Employe> listEmployes = employeDAO.selectAllEmployes();
        request.setAttribute("employes", listEmployes);
        request.getRequestDispatcher("employe-list.jsp").forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("employe-form.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Employe existingEmploye = employeDAO.selectEmploye(id);
        request.setAttribute("employe", existingEmploye);
        request.getRequestDispatcher("employe-form.jsp").forward(request, response);
    }

    private void insertEmploye(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String poste = request.getParameter("poste");
        double salaire = Double.parseDouble(request.getParameter("salaire"));

        Employe newEmploye = new Employe(nom, prenom, poste, salaire);
        employeDAO.insertEmploye(newEmploye);
        response.sendRedirect("list");
    }

    private void updateEmploye(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String poste = request.getParameter("poste");
        double salaire = Double.parseDouble(request.getParameter("salaire"));

        Employe employe = new Employe(id, nom, prenom, poste, salaire);
        employeDAO.updateEmploye(employe);
        response.sendRedirect("list");
    }

    private void deleteEmploye(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        employeDAO.deleteEmploye(id);
        response.sendRedirect("list");
    }
}
