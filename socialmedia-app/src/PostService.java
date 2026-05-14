import java.util.*;

public class PostService {

    public static void createPost(User currentUser, Scanner sc) {
        System.out.print("Enter post: ");
        String content = sc.nextLine();

        Post p = new Post(content, currentUser);
        currentUser.posts.add(p);

        System.out.println("Post created!");
    }

    public static void newsFeed(User currentUser, Scanner sc) {
        List<Post> feed = new ArrayList<>();

        for (User f : currentUser.friends) {
            feed.addAll(f.posts);
        }

        Collections.reverse(feed);

        for (Post p : feed) {
            System.out.println("\n" + p.author.name + ": " + p.content);
            System.out.println("Likes: " + p.likes);
            System.out.println("Comments: " + p.comments);

            System.out.println("1.Like 2.Comment 3.Skip");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                p.likes++;
                p.author.notifications.add(currentUser.name + " liked your post");
            } else if (ch == 2) {
                System.out.print("Comment: ");
                String c = sc.nextLine();
                p.comments.add(currentUser.name + ": " + c);
                p.author.notifications.add(currentUser.name + " commented");
            }
        }
    }
}