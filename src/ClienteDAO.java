package ejemploconexionjdbc;

import java.sql.*;

public class ClienteDAO {

    // 🟢 INSERTAR
    public void insertar(String nombre, String cedula, String telefono, String correo, String direccion) {

        String sql = "INSERT INTO cliente (nombre, cedula, telefono, correo, direccion) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, cedula);
            ps.setString(3, telefono);
            ps.setString(4, correo);
            ps.setString(5, direccion);

            ps.executeUpdate();
            System.out.println("✅ Cliente insertado correctamente");

        } catch (SQLException e) {
            System.out.println("❌ Error al insertar: " + e.getMessage());
        }
    }

    // 🔵 LISTAR
    public void listar() {

        String sql = "SELECT * FROM cliente";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- LISTA DE CLIENTES ---");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id_cliente") + " | " +
                        rs.getString("nombre") + " | " +
                        rs.getString("cedula") + " | " +
                        rs.getString("telefono") + " | " +
                        rs.getString("correo") + " | " +
                        rs.getString("direccion")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al listar: " + e.getMessage());
        }
    }

    // 🟡 ACTUALIZAR DINÁMICO
    public void actualizarCampo(int id, String campo, String nuevoValor) {

        // Validar campos permitidos
        if (!campo.equals("nombre") && !campo.equals("cedula") &&
            !campo.equals("telefono") && !campo.equals("correo") &&
            !campo.equals("direccion")) {

            System.out.println("❌ Campo no válido");
            return;
        }

        String sql = "UPDATE cliente SET " + campo + " = ? WHERE id_cliente = ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoValor);
            ps.setInt(2, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("✏️ Cliente actualizado correctamente");
            } else {
                System.out.println("❌ Cliente no encontrado");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar: " + e.getMessage());
        }
    }

    // 🔴 ELIMINAR
    public void eliminar(int id) {

        String sql = "DELETE FROM cliente WHERE id_cliente = ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("🗑️ Cliente eliminado correctamente");
            } else {
                System.out.println("❌ Cliente no encontrado");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar: " + e.getMessage());
        }
    }
}