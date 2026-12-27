//LUKEISHIA OSEI AGYEIWAA,22463858,Q4
 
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
            return "Notification failed: Invalid recipient.";
        }

        String shortenedMessage = message;

        if (message.length() > 30) {
            shortenedMessage = message.substring(0, 30) + "...";
        }

        return String.format(
            "%s notification sent to %s: %s | Cost: GHS %.2f",
            getChannel(),
            recipient,
            shortenedMessage,
            getCost()
        );
    }
}


