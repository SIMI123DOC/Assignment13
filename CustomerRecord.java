
public record CustomerRecord(String name, String email) {

    public CustomerRecord {
        email = email.trim().toLowerCase();
    }
}