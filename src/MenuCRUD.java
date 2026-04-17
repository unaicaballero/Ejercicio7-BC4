import java.sql.*;
import java.util.Scanner;

public class MenuCRUD {
    public static void mostrarMenu(){
        System.out.println("------MENU------");
        System.out.println("1: Insertar persona");
        System.out.println("2: Mostrar datos");
        System.out.println("3: Eliminar persona"); 
        System.out.println("4: Actualizar persona");
        System.out.println("5: Salir");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String url ="jdbc:oracle:thin:@localhost:1521:xe";
        String usuario = "RIBERA";
        String contraseña = "ribera";


        try(Connection conn = DriverManager.getConnection(url, usuario, contraseña);
            Statement statement = conn.createStatement();){

            int opcion;

            do {
                mostrarMenu();
                System.out.println("Elige una opcion");
                opcion = scanner.nextInt();

                switch (opcion){
                    case 1:
                        System.out.println("Ingrese el id del persona");
                        int id = scanner.nextInt();
                        System.out.println("Ingrese el nombre del persona");
                        String nombre = scanner.next();
                        System.out.println("Ingrese el salario del persona");
                        double salario = scanner.nextDouble();
                        String sql = "INSERT INTO EJEMPLOCONEXION (id, nombre, salario) VALUES (?, ?, ?)";
                        PreparedStatement stmt = conn.prepareStatement(sql);
                        stmt.setInt(1, id);
                        stmt.setString(2, nombre);
                        stmt.setDouble(3, salario);
                        stmt.executeUpdate();
                        System.out.println("Insertado correctamente");

                        break;

                    case 2:
                        System.out.println("Estas son las personas que hay en la tabla:");

                        String sql2 = "SELECT * FROM EJEMPLOCONEXION";
                        ResultSet rs = statement.executeQuery(sql2);

                        while (rs.next()) {
                            int id2 = rs.getInt("id");
                            String nombre2 = rs.getString("nombre");
                            Double salario2 = rs.getDouble("salario");

                            System.out.println("ID: " + id2 + " Nombre: " + nombre2 + " Salario: " + salario2);
                        }
                        break;

                    case 3:
                        System.out.println("Elige el id de la persona a eliminar");
                        int id3 = scanner.nextInt();
                        String sql3 = "DELETE FROM EJEMPLOCONEXION WHERE id = ?";
                        PreparedStatement stmt3 = conn.prepareStatement(sql3);
                        stmt3.setInt(1, id3);
                        int filasEliminadas = stmt3.executeUpdate();
                        System.out.println("Filas eliminadas: " + filasEliminadas);

                        break;

                    case 4:
                        System.out.println("Elige el salario a actualizar");
                        double salario4 = scanner.nextDouble();
                        System.out.println("Elige el nombre de la persona a actualizar");
                        String nombre4 = scanner.next();
                        String sql4 = "UPDATE EJEMPLOCONEXION SET salario = ? WHERE nombre = ?";
                        PreparedStatement stmt4 = conn.prepareStatement(sql4);
                        stmt4.setDouble(1, salario4);
                        stmt4.setString(2, nombre4);
                        int filasActualizadas = stmt4.executeUpdate();
                        System.out.println("Salario y filas actualizadas: " + filasActualizadas);

                        break;

                    case 5:
                        System.out.println("Saliendo del programa");
                        break;

                    default:
                        System.out.println("Dato no valido");

                }


            }while(opcion != 5);


        }catch(SQLException e ){
            System.out.println("Error al conectar" + e.getMessage());
        }

    }
}