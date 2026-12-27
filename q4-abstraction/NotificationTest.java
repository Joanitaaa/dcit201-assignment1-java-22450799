// Name: Khadijatu Joanita Alhassan | Student ID: 22450799 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        String longMessage = "This is a long SMS message that contains more than one hundred "
                + "and sixty characters so that the charging calculation can be tested correctly.";

        service.add(new SmsNotification("0241234567", longMessage));
        service.add(new EmailNotification("joanita@example.com", "Your registration is confirmed."));
        service.add(new PushNotification("tok_123456789", "You have a new update."));
        service.add(new SmsNotification("12345", "This recipient is invalid."));
        service.add(new PushNotification("bad_token", "Invalid device token test."));

        double total = service.sendAll();
        System.out.printf("Total cost of valid notifications: GHS %.2f%n", total);

        System.out.println("\\nScheduling valid schedulable notifications:");
        service.scheduleAll("2026-12-28 09:00");
    }
}
