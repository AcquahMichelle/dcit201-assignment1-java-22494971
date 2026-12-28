// Name: Michelle Acquah Oforiwa
// Student ID: 22494971
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start Monday."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your results are ready to view on the portal."));
        service.add(new PushNotification("tok_abc12345", "Assignment due soon."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new SmsNotification("0209876543", "A".repeat(170)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-10 09:00");
    }
}