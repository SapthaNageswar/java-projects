import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static User currentUser = null;

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1. Signup\n2. Login\n3. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> currentUser = UserService.signup();
                case 2 -> currentUser = UserService.login();
                case 3 -> System.exit(0);
            }

            if (currentUser != null) {
                userMenu();
            }
        }
    }

    static void userMenu() {
        while (true) {
            System.out.println("\nWelcome " + currentUser.name);
            System.out.println("1. Suggestions");
            System.out.println("2. Send Request");
            System.out.println("3. View Requests");
            System.out.println("4. Friends");
            System.out.println("5. Create Post");
            System.out.println("6. Feed");
            System.out.println("7. Notifications");
            System.out.println("8. Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> FriendService.showSuggestions(currentUser, UserService.users);
                case 2 -> FriendService.sendRequest(currentUser, UserService.users, sc);
                case 3 -> FriendService.manageRequests(currentUser);
                case 4 -> FriendService.viewFriends(currentUser);
                case 5 -> PostService.createPost(currentUser, sc);
                case 6 -> PostService.newsFeed(currentUser, sc);
                case 7 -> NotificationService.viewNotifications(currentUser);
                case 8 -> { currentUser = null; return; }
            }
        }
    }
}