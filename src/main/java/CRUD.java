import java.sql.*;
import java.util.*;

public class CRUD {

    //создание таблиц
    public void createTable (String tableName, Map<String, String> columns) {
        if (tableName == null || tableName.isBlank() || columns == null || columns.isEmpty()) return;

        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry: columns.entrySet()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(entry.getKey()).append(" ").append(entry.getValue());
        }
        String columnsPart = sb.toString();
        String sql = "CREATE TABLE IF NOT EXISTS " + tableName + " (" + columnsPart + ")";

        try (Connection conn = DBConnection.get();
        Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);

            System.out.println("Таблица создана или существовала");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //чтение таблиц
}
