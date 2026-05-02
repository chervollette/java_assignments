import java.sql.*;

public class RestaurantMenuCRUD {

    public static void main(String[] args) {

        try (Connection conn = DatabaseConnection.getConnection()) {

            Statement stmt = conn.createStatement();

            stmt.executeUpdate("DELETE FROM MenuItem");
            stmt.executeUpdate("DELETE FROM Restaurant");

            for (int i = 1; i <= 10; i++) {
                stmt.executeUpdate("INSERT INTO Restaurant (Name, Address) VALUES ('Restaurant" + i + "', 'Address" + i + "')");
            }

            stmt.executeUpdate("INSERT INTO Restaurant (Name, Address) VALUES ('Cafe Java', 'Main Street')");

            for (int i = 1; i <= 10; i++) {
                stmt.executeUpdate("INSERT INTO MenuItem (Name, Price, ResId) VALUES ('Item" + i + "', " + (i * 50) + ", " + i + ")");
            }

            stmt.executeUpdate("INSERT INTO MenuItem (Name, Price, ResId) VALUES ('Pasta Special', 80, (SELECT Id FROM Restaurant WHERE Name='Cafe Java'))");

            System.out.println("MenuItems with price <= 100:");
            ResultSet rs1 = stmt.executeQuery("SELECT * FROM MenuItem WHERE Price <= 100");
            ResultSetPrinter.print(rs1);

            System.out.println("MenuItems from Cafe Java:");
            ResultSet rs2 = stmt.executeQuery("SELECT m.* FROM MenuItem m JOIN Restaurant r ON m.ResId = r.Id WHERE r.Name = 'Cafe Java'");
            ResultSetPrinter.print(rs2);

            stmt.executeUpdate("UPDATE MenuItem SET Price = 200 WHERE Price <= 100");

            System.out.println("After update:");
            ResultSet rs3 = stmt.executeQuery("SELECT * FROM MenuItem");
            ResultSetPrinter.print(rs3);

            stmt.executeUpdate("DELETE FROM MenuItem WHERE Name LIKE 'P%'");

            System.out.println("After delete:");
            ResultSet rs4 = stmt.executeQuery("SELECT * FROM MenuItem");
            ResultSetPrinter.print(rs4);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}