package ejemploconexionjdbc;

import java.util.Scanner;

public class CRUD_Cliente {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ClienteDAO dao = new ClienteDAO();

        int opcion = 0;

        do {
            System.out.println("\n===== MENÚ CLIENTES =====");
            System.out.println("1. Insertar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Actualizar cliente");
            System.out.println("4. Eliminar cliente");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("❌ Debes ingresar un número");
                sc.nextLine();
                continue;
            }

            switch (opcion) {

                // 🟢 INSERTAR
                case 1:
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

                    if (nombre.isEmpty() || cedula.isEmpty()) {
                        System.out.println("❌ Nombre y cédula son obligatorios");
                        break;
                    }

                    dao.insertar(nombre, cedula, telefono, correo, direccion);
                    break;

                // 🔵 LISTAR
                case 2:
                    dao.listar();
                    break;

                // 🟡 ACTUALIZAR DINÁMICO
                case 3:
                    System.out.print("ID del cliente a actualizar: ");

                    try {
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.println("\n¿Qué deseas actualizar?");
                        System.out.println("1. Nombre");
                        System.out.println("2. Cédula");
                        System.out.println("3. Teléfono");
                        System.out.println("4. Correo");
                        System.out.println("5. Dirección");
                        System.out.print("Seleccione opción: ");

                        int opcionCampo = sc.nextInt();
                        sc.nextLine();

                        String campo = "";

                        switch (opcionCampo) {
                            case 1: campo = "nombre"; break;
                            case 2: campo = "cedula"; break;
                            case 3: campo = "telefono"; break;
                            case 4: campo = "correo"; break;
                            case 5: campo = "direccion"; break;
                            default:
                                System.out.println("❌ Opción inválida");
                                break;
                        }

                        if (!campo.isEmpty()) {
                            System.out.print("Ingrese el nuevo valor: ");
                            String nuevoValor = sc.nextLine();

                            dao.actualizarCampo(id, campo, nuevoValor);
                        }

                    } catch (Exception e) {
                        System.out.println("❌ Error en los datos");
                        sc.nextLine();
                    }
                    break;

                // 🔴 ELIMINAR
                case 4:
                    System.out.print("ID del cliente a eliminar: ");

                    try {
                        int idEliminar = sc.nextInt();
                        dao.eliminar(idEliminar);
                    } catch (Exception e) {
                        System.out.println("❌ ID inválido");
                        sc.nextLine();
                    }
                    break;

                // 🔚 SALIR
                case 5:
                    System.out.println("👋 Saliendo...");
                    break;

                default:
                    System.out.println("❌ Opción inválida");
            }

        } while (opcion != 5);

        sc.close();
    }
}