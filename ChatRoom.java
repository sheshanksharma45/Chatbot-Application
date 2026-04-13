package ChatApp;
public class ChatRoom {
    private String roomName;
    private Message[] messages;
    private int messageCount;

    public ChatRoom(String roomName, int capacity) {
        this.roomName = roomName;
        messages = new Message[capacity];
        messageCount = 0;
    }

    public void sendMessage(user user, String text) {
        if (messageCount < messages.length) {
            messages[messageCount] = new Message(user, text);
            messageCount++;
        } else {
            System.out.println("Chat is full!");
        }
    }

    public void displayChat() {
        System.out.println("\n--- Chat History ---");
        for (int i = 0; i < messageCount; i++) {
            System.out.println(messages[i].getMessage());
        }
    }
}