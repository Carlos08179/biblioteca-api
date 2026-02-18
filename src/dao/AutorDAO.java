package src.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import src.db.Conexion;
import src.models.Autor;

public class AutorDAO {

    public List<Autor> getAll() throws SQLException {
        List<Autor> lista = new ArrayList<>();
        String sql = "SELECT * FROM autores";
        try (Connection con = Conexion.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Autor(rs.getInt("id"), rs.getString("nombre"), rs.getString("nacionalidad")));
            }
        }
        return lista;
    }

    public Autor getById(int id) throws SQLException {
        String sql = "SELECT * FROM autores WHERE id = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Autor(rs.getInt("id"), rs.getString("nombre"), rs.getString("nacionalidad"));
            }
        }
        return null;
    }

    public void insert(Autor a) throws SQLException {
        String sql = "INSERT INTO autores (nombre, nacionalidad) VALUES (?, ?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getNacionalidad());
            ps.executeUpdate();
        }
    }

    public void update(Autor a) throws SQLException {
        String sql = "UPDATE autores SET nombre=?, nacionalidad=? WHERE id=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getNacionalidad());
            ps.setInt(3, a.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM autores WHERE id=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}