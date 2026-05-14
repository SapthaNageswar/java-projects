import java.util.*;

public class User {
    String name, dob, location, occupation;
    int age;

    List<User> friends = new ArrayList<>();
    List<User> requests = new ArrayList<>();
    List<Post> posts = new ArrayList<>();
    List<String> notifications = new ArrayList<>();

    public User(String name, String dob, int age, String location, String occupation) {
        this.name = name;
        this.dob = dob;
        this.age = age;
        this.location = location;
        this.occupation = occupation;
    }
}