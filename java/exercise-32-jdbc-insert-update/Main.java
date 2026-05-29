import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

class StudentDAO {
    private final Connection connection;

    StudentDAO(Connection connection) {
        this.connection = connection;
    }

    void insertStudent(String name) throws Exception {
        String sql = "INSERT INTO students (name) VALUES (?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.executeUpdate();
        }
    }

    void updateStudent(int id, String name) throws Exception {
        String sql = "UPDATE students SET name = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setInt(2, id);
            statement.executeUpdate();
        }
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/school";
        try (Connection connection = DriverManager.getConnection(url, "root", "password")) {
            StudentDAO dao = new StudentDAO(connection);
            dao.insertStudent("Charlie");
            dao.updateStudent(1, "Alice Johnson");
            System.out.println("Insert and update completed.");
        }
    }
}
