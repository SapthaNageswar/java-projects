    import java.util.*;

public class FriendService {

    public static void showSuggestions(User currentUser, List<User> users) {
        System.out.println("\nSuggestions:");

        for (User u : users) {
            if (u != currentUser && !currentUser.friends.contains(u)) {
                int mutual = countMutual(currentUser, u);
                if (mutual > 0) {
                    System.out.println(u.name + " (Mutual Friends: " + mutual + ")");
                }
            }
        }
    }

    public static int countMutual(User a, User b) { 
        int count = 0;
        for (User f : a.friends) {
            if (b.friends.contains(f)) count++;
        }
        return count;
    }

    public static void sendRequest(User currentUser, List<User> users, Scanner sc) {
        System.out.print("Enter user name: ");
        String name = sc.nextLine();

        for (User u : users) {
            if (u.name.equalsIgnoreCase(name)) {
                u.requests.add(currentUser);
                u.notifications.add(currentUser.name + " sent request");
                System.out.println("Request sent!");
                return;
            }
        }
    }

    public static void manageRequests(User currentUser) {
        Scanner sc = new Scanner(System.in);

        for (User u : currentUser.requests) {
            System.out.println("Request from: " + u.name);
            System.out.println("1.Accept 2.Reject");
            int ch = sc.nextInt();

            if (ch == 1) {
                currentUser.friends.add(u);
                u.friends.add(currentUser);
                u.notifications.add(currentUser.name + " accepted request");
            }
        }
        currentUser.requests.clear();
    }

    public static void viewFriends(User currentUser) {
        for (User f : currentUser.friends) {
            System.out.println(f.name + " | " + f.age + " | " + f.location + " | " + f.occupation);
        }
    }
}