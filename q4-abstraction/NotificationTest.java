public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0244123456",
                "Your OTP code is 123456. Do not share it with anyone. "
                + "This message is intentionally made very long so that it goes over one hundred and sixty characters and costs more than one SMS segment."));
        service.add(new SmsNotification("12345", "Hello"));
        service.add(new EmailNotification("ama@example.com", "Welcome to the platform"));
        service.add(new EmailNotification("ama.example.com", "Welcome"));
        service.add(new PushNotification("tok_12345678", "You have a new message"));
        service.add(new PushNotification("device-001", "You have a new message"));

        service.sendAll();
        service.scheduleAll("2026-12-28 09:00");
    }
}