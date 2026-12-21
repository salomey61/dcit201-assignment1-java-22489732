// Name: SALOMEY APPIAH
// Student ID: 22489732
// Question 4: Abstraction (NotificationTest)

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longText = "Dear student, the end of semester examination timetable has been released. "
                + "Please check the faculty notice board and the student portal for your venues and times. "
                + "Remember to carry your student ID card to every paper. Good luck with your preparation.";

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new SmsNotification("0241234567", longText));
        service.add(new SmsNotification("12345", "This one has a bad number."));
        service.add(new EmailNotification("ama@ug.edu.gh", "Your results are ready."));
        service.add(new EmailNotification("not-an-email", "Bad email address."));
        service.add(new PushNotification("tok_abcdef123456", "New notice on the portal."));
        service.add(new PushNotification("tok_1", "Token too short."));

        double total = service.sendAll();
        System.out.println();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        System.out.println();
        service.scheduleAll("2026-01-15 09:00");
    }
}
