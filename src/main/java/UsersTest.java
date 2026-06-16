import java.util.List;

public class UsersTest {
    public static void main(String[] args) {
        User testUser = new User("Git test", "git@test.ru");
        Users usersRepo = new Users();

        User createdUser = usersRepo.create(testUser);
        System.out.println("Создан пользователь с id: " + createdUser.getId());

        List<User> allUsers = usersRepo.read();
        boolean found = false;
        for (User user: allUsers) {
            if (user.getId() == createdUser.getId()) {
                found = true;
                System.out.println("Найден в базе: " + user);
                break;
            }
        }

        if (found) {
            System.out.println("Тест пройден: пользователь создан и найден.");
        } else {
            System.out.println("Тест провален: пользователь не найденю");
        }

    }
}