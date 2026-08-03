package util;

public class ValidationUtil {

    public static boolean isPhoneValid(String phone) {
        return phone.matches("[0-9]{10}");
    }

    public static boolean isAmountValid(String amount) {
        return amount.matches("[0-9]+(\\.[0-9]{1,2})?");
    }
}