package ChatApp;
public class user {
    private String username;
    private boolean isOnline;

    public user(String username) {
        this.username = username;
        this.isOnline = true;
    }

    public String getUsername() {
        return username;
    }

    public boolean isOnline() {
        return isOnline;
    }
}