import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.sql.*;

public class RestaurantMenuApp extends Application {

    private TextArea outputArea;

    @Override
    public void start(Stage stage) {

        outputArea = new TextArea();
        outputArea.setEditable(false);

        Button insertBtn = new Button("Insert");
        Button selectBtn = new Button("Select");
        Button updateBtn = new Button("Update");
        Button deleteBtn = new Button("Delete");

        insertBtn.setOnAction(e -> insertRecords());
        selectBtn.setOnAction(e -> selectRecords());
        updateBtn.setOnAction(e -> updateRecords());
        deleteBtn.setOnAction(e -> deleteRecords());

        VBox vbox = new VBox(10, insertBtn, selectBtn, updateBtn, deleteBtn, outputArea);

        stage.setScene(new Scene(vbox, 600, 400));
        stage.setTitle("CRUD App");
        stage.show();
    }

    private void insertRecords() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("DELETE FROM MenuItem");
            stmt.executeUpdate("DELETE FROM Restaurant");

            for (int i = 1; i <= 10; i++) {
                stmt.executeUpdate("INSERT INTO Restaurant (Name, Address) VALUES ('Restaurant" + i + "', 'Address" + i + "')");
            }

            outputArea.setText("Inserted successfully");

        } catch (Exception e) {
            outputArea.setText(e.getMessage());
        }
    }

    private void selectRecords() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            ResultSet rs = stmt.executeQuery("SELECT * FROM MenuItem");

            while (rs.next()) {
                outputArea.appendText(rs.getString(1) + "\n");
            }

        } catch (Exception e) {
            outputArea.setText(e.getMessage());
        }
    }

    private void updateRecords() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("UPDATE MenuItem SET Price = 200 WHERE Price <= 100");
            outputArea.setText("Updated!");

        } catch (Exception e) {
            outputArea.setText(e.getMessage());
        }
    }

    private void deleteRecords() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("DELETE FROM MenuItem WHERE Name LIKE 'P%'");
            outputArea.setText("Deleted!");

        } catch (Exception e) {
            outputArea.setText(e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch();
    }
}