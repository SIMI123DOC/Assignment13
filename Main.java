
import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        // TASK 1: CUSTOMER DE-DUPLICATION

        System.out.println("===== CUSTOMER DE-DUPLICATION =====");

        Customer c1 = new Customer("Arun", " ARUN@gmail.com ");
        Customer c2 = new Customer("Priya", "priya@gmail.com");
        Customer c3 = new Customer("Arun Kumar", "arun@gmail.com");

        Set<Customer> customers = new HashSet<>();

        customers.add(c1);
        customers.add(c2);
        customers.add(c3);

        System.out.println("Total unique customers: " + customers.size());

        for (Customer c : customers) {
            System.out.println(c);
        }

        System.out.println("\n===== EQUALS AND HASHCODE =====");

        System.out.println("c1 equals c3: " + c1.equals(c3));

        System.out.println("Same hashCode: "
                + (c1.hashCode() == c3.hashCode()));

        // TASK 2: RECORD COMPARISON

        System.out.println("\n===== RECORD COMPARISON =====");

        CustomerRecord r1 =
                new CustomerRecord("Arun", "ARUN@gmail.com");

        CustomerRecord r2 =
                new CustomerRecord("Arun Kumar", "arun@gmail.com");

        System.out.println("Record 1: " + r1);
        System.out.println("Record 2: " + r2);

        System.out.println("Record equals: " + r1.equals(r2));

        // TASK 3: STRING CLEANING

        System.out.println("\n===== STRING CLEANING =====");

        String name = "  Arun Kumar  ";

        String cleanedName = StringUtils.cleanTrim(name);

        System.out.println("Original name: [" + name + "]");
        System.out.println("Cleaned name: [" + cleanedName + "]");

        String email = "  ARUN@GMAIL.COM  ";

        System.out.println("Normalized email: "
                + StringUtils.normalize(email));

        String[] parts = StringUtils.splitName(name);

        System.out.println("First name: " + parts[0]);
        System.out.println("Last name: " + parts[1]);

        String phone = "9876543210";

        System.out.println("Masked phone: "
                + StringUtils.maskPhone(phone));

        // STRING IMMUTABILITY

        System.out.println("\n===== STRING IMMUTABILITY =====");

        String original = "  Hello Java  ";

        original.trim();

        System.out.println("After trim without assignment: ["
                + original + "]");

        String trimmed = original.trim();

        System.out.println("After assigning trim result: ["
                + trimmed + "]");

        // STRING CONSTANT POOL

        System.out.println("\n===== STRING CONSTANT POOL =====");

        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        System.out.println("s1 == s2: " + (s1 == s2));

        System.out.println("s1 == s3: " + (s1 == s3));

        System.out.println("s1.equals(s3): " + s1.equals(s3));

        // TASK 4: NOTIFIER

        System.out.println("\n===== NOTIFICATION =====");

        Notifier.notificationInfo();

        Notifier emailNotifier = new EmailNotifier();

        emailNotifier.sendNotification("Welcome to our CRM");
        emailNotifier.notificationStatus();

        Notifier smsNotifier = new SmsNotifier();

        smsNotifier.sendNotification("Your account is created");
        smsNotifier.notificationStatus();

        // TASK 5: MARKER INTERFACE

        System.out.println("\n===== MARKER INTERFACE =====");

        if (c1 instanceof Auditable) {
            System.out.println("Customer supports auditing");
        }

        // FUNCTIONAL INTERFACE

        System.out.println("\n===== FUNCTIONAL INTERFACE =====");

        CustomerAction action = customer -> {
            System.out.println("Performing action for: " + customer);
        };

        action.perform(c1);

    }
}