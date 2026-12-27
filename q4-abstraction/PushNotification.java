// LUKEISHIA OSEI AGYEIWAA, 22463858, Q4

public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && !getRecipient().trim().isEmpty();
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
