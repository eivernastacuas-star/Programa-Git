package co.sena.ganaderia.controlador;

import co.sena.ganaderia.dao.AnimalDAO;
import co.sena.ganaderia.modelo.Animal;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

/** Atiende el formulario web y coordina operaciones GET y POST del CRUD. */
@WebServlet("/animales")
public class AnimalServlet extends HttpServlet {
    private final AnimalDAO animalDAO = new AnimalDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        try {
            if ("eliminar".equals(accion)) {
                animalDAO.eliminar(Integer.parseInt(request.getParameter("id")));
                response.sendRedirect(request.getContextPath() + "/animales?mensaje=eliminado");
                return;
            }
            request.setAttribute("animales", animalDAO.listar());
            request.setAttribute("mensaje", request.getParameter("mensaje"));
            request.getRequestDispatcher("/WEB-INF/vistas/animales.jsp").forward(request, response);
        } catch (SQLException | NumberFormatException e) {
            throw new ServletException("No fue posible consultar los animales.", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String identificacion = request.getParameter("identificacion").trim();
        String raza = request.getParameter("raza").trim();
        String sexo = request.getParameter("sexo");
        String fecha = request.getParameter("fechaNacimiento");
        if (identificacion.isBlank() || raza.isBlank() || sexo == null || fecha == null || fecha.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/animales?mensaje=datos_invalidos");
            return;
        }
        Animal animal = new Animal(0, identificacion, raza, sexo, fecha);
        String accion = request.getParameter("accion");
        try {
            if ("actualizar".equals(accion)) {
                animal.setId(Integer.parseInt(request.getParameter("id")));
                animalDAO.actualizar(animal);
                response.sendRedirect(request.getContextPath() + "/animales?mensaje=actualizado");
            } else {
                animalDAO.crear(animal);
                response.sendRedirect(request.getContextPath() + "/animales?mensaje=creado");
            }
        } catch (SQLException | NumberFormatException e) {
            throw new ServletException("No fue posible guardar el animal. Verifique que la identificación no esté repetida.", e);
        }
    }
}
