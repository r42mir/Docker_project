import java.sql.*;
import java.util.*;

public class Users {

    //создание
    public User create(User user) {
        if (user == null) return new User();

        String sql = "INSERT INTO users (name, email) VALUES (?, ?)";

        try (Connection conn = DBConnection.get();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());

            int rowsCreated = stmt.executeUpdate();
            ResultSet resultSet = stmt.getGeneratedKeys();
            if (resultSet.next()) {
                int id = resultSet.getInt(1);
                user.setId(id);
                }

            System.out.println("Добавлено строк: " + rowsCreated);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }


    //чтение
    public List<User> read() {
        String sql = "SELECT * FROM users";

        List<User> result = new ArrayList<>();

        try (Connection conn = DBConnection.get();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet resultSet = stmt.executeQuery();

            while (resultSet.next()) {
                User user = new User();
                user.setId(resultSet.getInt("id"));
                user.setName(resultSet.getString("name"));
                user.setEmail(resultSet.getString("email"));
                user.setCreated_at(resultSet.getDate("created_at").toLocalDate());
                result.add(user);
            }
            System.out.println("Найдено пользователей: " + result.size());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }


    //обновление
    public void update(User user) {
        if (user == null) return;
        String sql = "UPDATE users SET name = ?, email = ? WHERE id = ?";

        try (Connection conn = DBConnection.get();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            if(user.getId() > 0) {
                stmt.setInt(3, user.getId());
            } else {
                System.out.println("Некорректный id");
                return;
            }

            int rowsUpdated = stmt.executeUpdate();
            System.out.println("Обновлено строк: " + rowsUpdated);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    //удаление
    public void delete(int id) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection conn = DBConnection.get();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (id > 0) {
                stmt.setInt(1, id);
            } else {
                System.out.println("Некорректный id");
                return;
            }
            int rowsDeleted = stmt.executeUpdate();
            System.out.println("Удалено строк: " + rowsDeleted);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
