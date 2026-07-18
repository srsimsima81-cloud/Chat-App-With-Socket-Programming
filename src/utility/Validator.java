package utility;

/*
 * Utility class for validating
 * user inputs.
 */
public class Validator {

    /*
     * Checks username validity
     */
    public static boolean validateUsername(String username) {

        if (username == null)
            return false;

        username = username.trim();

        return username.length() >= 3
                && username.matches("[a-zA-Z0-9_]+");
    }

    /*
     * Checks message validity
     */
    public static boolean validateMessage(String message) {

        if (message == null)
            return false;

        return !message.trim().isEmpty();
    }

}