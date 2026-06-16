import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UsersAutoTest {
    @Test
    public void testCreateAndFindUser() {
        User testUser = new User("Junit Test", "junit@test.ru");
        Users usersRepo = new Users();

        User createdUser = usersRepo.create(testUser);
        System.out.println("Создан id: " + createdUser.getId());

        assertTrue(createdUser.getId() > 0, "id должен быть больше 0");

        List<User> allUsers = usersRepo.read();
        boolean found = allUsers.stream()
                .anyMatch(u -> u.getId() == createdUser.getId());

        assertTrue(found, "Пользователь должен быть в списке");

        System.out.println("Тест пройден");
    }
}
