import java.util.ArrayList;
import java.util.List;

class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        notifications.add(n);
    }

    public void sendAll() {
        double totalCost = 0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }
        System.out.printf("Total cost: GHS %.2f%n", totalCost);
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n instanceof Schedulable) {
                System.out.println(((Schedulable) n).schedule(dateTime));
            }
        }
    }
}