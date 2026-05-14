import java.util.*;

public class UserService {
    static Scanner sc = new Scanner(System.in);
    static List<User> users = new ArrayList<>();

    public static User signup() {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("DOB: ");
        String dob = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Location: ");
        String location = sc.nextLine();

        System.out.print("Occupation: ");
        String occupation = sc.nextLine();

        User user = new User(name, dob, age, location, occupation);
        users.add(user);

        System.out.println("Signup successful!");
        return user;
    }

    public static User login() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        for (User u : users) {
            if (u.name.equalsIgnoreCase(name)) {
                return u;
            }
        }
        System.out.println("User not found!");
        return null;
    }
}