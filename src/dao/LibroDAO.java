package src.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import src.db.Conexion;
import src.models.Libro;

public class LibroDAO {

    public List<Libro> getAll() throws SQLException {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        try (Connection con = Conexion.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Libro(rs.getInt("id"), rs.getString("titulo"), rs.getInt("anio"), rs.getInt("autor_id")));
            }
        }
        return lista;
    }

    public Libro getById(int id) throws SQLException {
        String sql = "SELECT * FROM libros WHERE id = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Libro(rs.getInt("id"), rs.getString("titulo"), rs.getInt("anio"), rs.getInt("autor_id"));
            }
        }
        return null;
    }

    public void insert(Libro l) throws SQLException {
        String sql = "INSERT INTO libros (titulo, anio, autor_id) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, l.getTitulo());
            ps.setInt(2, l.getAnio());
            ps.setInt(3, l.getAutorId());
            ps.executeUpdate();
        }
    }

    public void update(Libro l) throws SQLException {
        String sql = "UPDATE libros SET titulo=?, anio=?, autor_id=? WHERE id=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, l.getTitulo());
            ps.setInt(2, l.getAnio());
            ps.setInt(3, l.getAutorId());
            ps.setInt(4, l.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM libros WHERE id=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}