import java.time.LocalDate;

public class User {

    //поля таблицы users
    private int id;
    private String name;
    private String email;
    private LocalDate created_at;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public User() {}

    //геттеры
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public LocalDate getCreated_at() {
        return created_at;
    }

    //сеттеры
    public void setName(String newName) {
        this.name = newName;
    }
    public void setEmail(String newEmail) {
        this.email = newEmail;
    }
    public void setId(int newId) {
        this.id = newId;
    }
    public void setCreated_at(LocalDate newCreated_at) {
        this.created_at = newCreated_at;
    }

    @Override
    public String toString() {
        return "id: " + id + ", name: " + name + ", email: " + email + ", created_at: " + created_at;
    }
}
