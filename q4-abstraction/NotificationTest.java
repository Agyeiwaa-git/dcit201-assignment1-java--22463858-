
// LUKEISHIA OSEI AGYEIWAA, 22463858, Q4

public class NotificationTest {

    public static void main(String[] args) {

        SmsNotification sms = new SmsNotification(
            "0246180643",
            "Your registration was successful. Welcome to the University of Ghana. Please check your student portal for more information. Remember to complete your course registration before the deadline and keep a copy of your confirmation for future reference."
        );

        EmailNotification email = new EmailNotification(
            "agyeiwaalukeishia@gmail.com",
            "Your examination timetable is ready."
        );

        PushNotification push = new PushNotification(
            "tok_123456789",
            "You have a new notification."
        );

        SmsNotification invalidSms = new SmsNotification(
            "12345",
            "This notification has an invalid phone number."
        );

        NotificationService service = new NotificationService();

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);

        System.out.println("SENDING NOTIFICATIONS");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal notification cost: GHS %.2f%n", totalCost);

        System.out.println("\nSCHEDULING NOTIFICATIONS");

        service.scheduleAll("2026-12-28 09:00");
    }
}
