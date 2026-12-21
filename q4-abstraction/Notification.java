// Name: SALOMEY APPIAH
// Student ID: 22489732
// Question 4: Abstraction (Notification)

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid recipient '" + recipient + "' for " + getChannel();
        }
        String shortMessage = message;
        if (message.length() > 30) {
            shortMessage = message.substring(0, 30) + "...";
        }
        return "[" + getChannel() + "] To: " + recipient + " | " + shortMessage
                + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}
