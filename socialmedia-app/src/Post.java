import java.util.*;

public class Post {
    String content;
    User author;
    int likes = 0;
    List<String> comments = new ArrayList<>();

    public Post(String content, User author) {
        this.content = content;
        this.author = author;
    }
}