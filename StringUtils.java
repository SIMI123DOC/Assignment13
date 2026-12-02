
public class StringUtils {

    public static String cleanTrim(String value) {
        return value.trim();
    }

    public static String normalize(String value) {
        return value.trim().toLowerCase();
    }

    public static String[] splitName(String fullName) {
        return fullName.trim().split("\\s+");
    }

    public static String maskPhone(String phone) {

        if (phone.length() <= 4) {
            return phone;
        }

        return "*".repeat(phone.length() - 4)
                + phone.substring(phone.length() - 4);
    }
}