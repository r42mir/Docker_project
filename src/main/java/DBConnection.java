
import java.sql.*;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/aqa_crud";
    private static final String USER = "postgres";
    private static final String PASSWORD = "123Pos";

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
