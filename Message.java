package ChatApp;
import java.time.LocalTime;

public class Message {
    private user sender;
    private String content;
    private String timestamp;

    public Message(user sender, String content) {
        this.sender = sender;
        this.content = content;
        this.timestamp = LocalTime.now().withNano(0).toString();
    }

    public String getMessage() {
        return "[" + timestamp + "] " + sender.getUsername() + ": " + content;
    }
}