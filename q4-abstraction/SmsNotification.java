//LUKEISHIA OSEI AGYEIWAA,22463858,Q4

public class SmsNotification extends Notification implements Schedulable{
  
public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int messageLength = getMessage().length();
        int units = (int) Math.ceil(messageLength / 160.0);

        return units * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime;
    }
    
  }