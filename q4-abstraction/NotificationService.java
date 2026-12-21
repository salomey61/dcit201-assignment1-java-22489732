// Name: SALOMEY APPIAH
// Student ID: 22489732
// Question 4: Abstraction (NotificationService)

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        notifications.add(n);
    }

    // Prints each result and returns the total cost of the valid notifications
    public double sendAll() {
        double total = 0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total = total + n.getCost();
            }
        }
        return total;
    }

    // Schedules only valid notifications that are Schedulable
    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable) {
                Schedulable s = (Schedulable) n;
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}
