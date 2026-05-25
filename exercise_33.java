import java.sql.*;

public class exercise_33 {
    private static final String URL      = "jdbc:mysql://localhost:3306/bank";
    private static final String USER     = "root";
    private static final String PASSWORD = "your_password";

    public void transfer(int fromId, int toId, double amount) {
        String debit  = "UPDATE accounts SET balance = balance - ? WHERE id = ?";
        String credit = "UPDATE accounts SET balance = balance + ? WHERE id = ?";

        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            conn.setAutoCommit(false);

            String checkSql = "SELECT balance FROM accounts WHERE id = ?";
            try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                checkStmt.setInt(1, fromId);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next() && rs.getDouble("balance") < amount) {
                    throw new SQLException("Insufficient balance in account " + fromId);
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(debit)) {
                ps.setDouble(1, amount);
                ps.setInt(2, fromId);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(credit)) {
                ps.setDouble(1, amount);
                ps.setInt(2, toId);
                ps.executeUpdate();
            }

            conn.commit();
            System.out.printf("Transfer of %.2f from Account %d to Account %d successful.%n",
                              amount, fromId, toId);

        } catch (SQLException e) {
            System.out.println("Transaction failed: " + e.getMessage());
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("Transaction rolled back.");
                } catch (SQLException ex) {
                    System.out.println("Rollback failed: " + ex.getMessage());
                }
            }
        } finally {
            if (conn != null) {
                try { conn.close(); } catch (SQLException e) { /* ignore */ }
            }
        }
    }

    public static void main(String[] args) {
        exercise_33 bt = new exercise_33();
        bt.transfer(1, 2, 500.00);
    }
}