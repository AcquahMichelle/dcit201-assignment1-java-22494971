// Name: Michelle Acquah Oforiwa
// Student ID: 22494971
// Question 4

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "Email"; }

    @Override
    public boolean isValidRecipient() {
        int at = getRecipient().indexOf('@');   // -1 if there is no @
        return at != -1 && getRecipient().indexOf('.', at + 1) != -1;
    }

    @Override
    public double getCost() { return 0; }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}