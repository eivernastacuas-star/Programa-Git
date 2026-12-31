package co.sena.ganaderia.dao;

import co.sena.ganaderia.infraestructura.ConexionBD;
import co.sena.ganaderia.modelo.Animal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Operaciones de persistencia del módulo de animales usando consultas preparadas. */
public class AnimalDAO {
    public List<Animal> listar() throws SQLException {
        List<Animal> animales = new ArrayList<>();
        String sql = "SELECT id, identificacion, raza, sexo, fecha_nacimiento FROM animales ORDER BY id DESC";
        try (Connection c = ConexionBD.obtenerConexion(); PreparedStatement p = c.prepareStatement(sql); ResultSet r = p.executeQuery()) {
            while (r.next()) animales.add(mapear(r));
        }
        return animales;
    }

    public void crear(Animal animal) throws SQLException {
        String sql = "INSERT INTO animales(identificacion, raza, sexo, fecha_nacimiento) VALUES (?, ?, ?, ?)";
        try (Connection c = ConexionBD.obtenerConexion(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, animal.getIdentificacion()); p.setString(2, animal.getRaza());
            p.setString(3, animal.getSexo()); p.setString(4, animal.getFechaNacimiento()); p.executeUpdate();
        }
    }

    public void actualizar(Animal animal) throws SQLException {
        String sql = "UPDATE animales SET identificacion=?, raza=?, sexo=?, fecha_nacimiento=? WHERE id=?";
        try (Connection c = ConexionBD.obtenerConexion(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, animal.getIdentificacion()); p.setString(2, animal.getRaza());
            p.setString(3, animal.getSexo()); p.setString(4, animal.getFechaNacimiento()); p.setInt(5, animal.getId()); p.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        try (Connection c = ConexionBD.obtenerConexion(); PreparedStatement p = c.prepareStatement("DELETE FROM animales WHERE id=?")) {
            p.setInt(1, id); p.executeUpdate();
        }
    }

    private Animal mapear(ResultSet r) throws SQLException {
        return new Animal(r.getInt("id"), r.getString("identificacion"), r.getString("raza"),
                r.getString("sexo"), r.getString("fecha_nacimiento"));
    }
}
