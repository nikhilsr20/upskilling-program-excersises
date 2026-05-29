import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Main {
    static void transfer(Connection connection, int fromId, int toId, double amount) throws Exception {
        try {
            connection.setAutoCommit(false);

            try (PreparedStatement debit = connection.prepareStatement(
                    "UPDATE accounts SET balance = balance - ? WHERE id = ? AND balance >= ?");
                 PreparedStatement credit = connection.prepareStatement(
                         "UPDATE accounts SET balance = balance + ? WHERE id = ?")) {

                debit.setDouble(1, amount);
                debit.setInt(2, fromId);
                debit.setDouble(3, amount);
                int debited = debit.executeUpdate();

                credit.setDouble(1, amount);
                credit.setInt(2, toId);
                int credited = credit.executeUpdate();

                if (debited == 1 && credited == 1) {
                    connection.commit();
                    System.out.println("Transfer committed.");
                } else {
                    connection.rollback();
                    System.out.println("Transfer rolled back.");
                }
            }
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/bank";
        try (Connection connection = DriverManager.getConnection(url, "root", "password")) {
            transfer(connection, 1, 2, 500.00);
        }
    }
}
