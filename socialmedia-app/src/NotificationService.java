public class NotificationService {

    public static void viewNotifications(User currentUser) {
        for (String n : currentUser.notifications) {
            System.out.println(n);
        }
        currentUser.notifications.clear();
    }
}