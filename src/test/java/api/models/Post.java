package api.models; // We keep API request/response models separate from test classes.

public class Post {

    // These fields match the JSONPlaceholder "post" structure.
    // Example JSON:
    // { "userId": 1, "id": 1, "title": "...", "body": "..." }

    private Integer userId; // Use Integer (not int) so it can be null if we don't set it.
    private Integer id;
    private String title;
    private String body;

    // A no-argument constructor is required by many JSON libraries (including Jackson).
    public Post() {}

    // Convenience constructor so tests can quickly create objects.
    public Post(Integer userId, String title, String body) {
        this.userId = userId;
        this.title = title;
        this.body = body;
    }

    // Getters and setters allow Jackson to read/write fields when converting to/from JSON.
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }
}