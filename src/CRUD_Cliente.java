package ejemploconexionjdbc;

// Importamos librerías necesarias para conexión y manejo de datos
import java.sql.*;
import java.util.Scanner;

// Clase principal del programa
public class CRUD_Cliente {

    // Método principal donde inicia el programa
    public static void main(String[] args) {

        // 🔹 Datos de conexión a la base de datos
        String url = "jdbc:mysql://localhost:3306/gestion_ventas_inventario";
        String usuario = "root";
        String password = "admin";

        // Objeto Scanner para leer datos del usuario
        Scanner sc = new Scanner(System.in);

        // Variable para almacenar la opción del menú
        int opcion = 0;

        try {
            // 🔹 Establecer conexión con la base de datos
            Connection conexion = DriverManager.getConnection(url, usuario, password);

            // 🔁 Bucle del menú (se repite hasta que el usuario salga)
            do {
                // Mostrar menú en consola
                System.out.println("\n===== MENÚ CLIENTES =====");
                System.out.println("1. Insertar cliente");
                System.out.println("2. Listar clientes");
                System.out.println("3. Actualizar cliente");
                System.out.println("4. Eliminar cliente");
                System.out.println("5. Salir");

                System.out.print("Seleccione una opción: ");

                // 🔴 Validación: evita que el usuario ingrese letras
                try {
                    opcion = sc.nextInt();
                    sc.nextLine(); // limpiar buffer
                } catch (Exception e) {
                    System.out.println("\n❌ ERROR: Debes ingresar un número válido\n");
                    sc.nextLine(); // limpiar entrada incorrecta
                    continue; // vuelve al menú
                }

                // 🔴 Validación: opción fuera de rango
                if (opcion < 1 || opcion > 5) {
                    System.out.println("\n❌ ERROR: Opción fuera de rango\n");
                    continue;
                }

                // 🔽 Evaluar la opción elegida
                switch (opcion) {

                    // 🟢 INSERTAR CLIENTE
                    case 1:
                        // Solicitar datos al usuario
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Cédula: ");
                        String cedula = sc.nextLine();

                        System.out.print("Teléfono: ");
                        String telefono = sc.nextLine();

                        System.out.print("Correo: ");
                        String correo = sc.nextLine();

                        System.out.print("Dirección: ");
                        String direccion = sc.nextLine();

                        // Crear consulta SQL con parámetros (PreparedStatement)
                        PreparedStatement psInsert = conexion.prepareStatement(
                                "INSERT INTO cliente (nombre, cedula, telefono, correo, direccion) VALUES (?, ?, ?, ?, ?)"
                        );

                        // Asignar valores a los parámetros
                        psInsert.setString(1, nombre);
                        psInsert.setString(2, cedula);
                        psInsert.setString(3, telefono);
                        psInsert.setString(4, correo);
                        psInsert.setString(5, direccion);

                        // Ejecutar inserción
                        psInsert.executeUpdate();

                        System.out.println("✅ Cliente insertado correctamente");
                        break;

                    // 🔵 LISTAR CLIENTES
                    case 2:
                        // Crear objeto Statement para ejecutar consulta
                        Statement st = conexion.createStatement();

                        // Ejecutar consulta SELECT
                        ResultSet rs = st.executeQuery("SELECT * FROM cliente");

                        System.out.println("\n--- LISTA DE CLIENTES ---");

                        // Recorrer resultados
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
                        break;

                    // 🟡 ACTUALIZAR CLIENTE
                    case 3:
                        // Pedir ID del cliente a actualizar
                        System.out.print("ID del cliente a actualizar: ");
                        int idActualizar = sc.nextInt();
                        sc.nextLine();

                        // Pedir nuevo dato
                        System.out.print("Nuevo teléfono: ");
                        String nuevoTelefono = sc.nextLine();

                        // Consulta SQL de actualización
                        PreparedStatement psUpdate = conexion.prepareStatement(
                                "UPDATE cliente SET telefono = ? WHERE id_cliente = ?"
                        );

                        // Asignar valores
                        psUpdate.setString(1, nuevoTelefono);
                        psUpdate.setInt(2, idActualizar);

                        // Ejecutar actualización
                        int filasActualizadas = psUpdate.executeUpdate();

                        // Verificar si se actualizó
                        if (filasActualizadas > 0) {
                            System.out.println("✏️ Cliente actualizado correctamente");
                        } else {
                            System.out.println("❌ No se encontró el cliente");
                        }
                        break;

                    // 🔴 ELIMINAR CLIENTE
                    case 4:
                        // Pedir ID a eliminar
                        System.out.print("ID del cliente a eliminar: ");
                        int idEliminar = sc.nextInt();

                        // Consulta SQL de eliminación
                        PreparedStatement psDelete = conexion.prepareStatement(
                                "DELETE FROM cliente WHERE id_cliente = ?"
                        );

                        // Asignar ID
                        psDelete.setInt(1, idEliminar);

                        // Ejecutar eliminación
                        int filasEliminadas = psDelete.executeUpdate();

                        // Verificar resultado
                        if (filasEliminadas > 0) {
                            System.out.println("❌ Cliente eliminado correctamente");
                        } else {
                            System.out.println("❌ No se encontró el cliente");
                        }
                        break;

                    // 🔚 SALIR
                    case 5:
                        System.out.println("👋 Saliendo del sistema...");
                        break;
                }

            } while (opcion != 5); // repetir hasta salir

            // 🔒 Cerrar recursos
            sc.close();
            conexion.close();

        } catch (Exception e) {
            // Manejo de errores
            e.printStackTrace();
        }
    }
}}