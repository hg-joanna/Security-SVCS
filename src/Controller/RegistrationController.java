package Controller;

import org.mindrot.jbcrypt.BCrypt;
import java.sql.Timestamp;
import java.util.Date;
import java.util.regex.Pattern;

public class RegistrationController {

    SQLite db = new SQLite();

    // Password policy: 1 uppercase, 1 lowercase, 1 digit, 1 special char; 8-20 chars
    private static final String PASSWORD_REGEX =
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%?&_])[A-Za-z\\d@$!%?&_]{8,20}$";
    private static final Pattern PASSWORD_PATTERN = Pattern.compile(PASSWORD_REGEX);

    // Username policy: letters, numbers; 5-15 chars
    private static final String USERNAME_REGEX = "^[a-zA-Z0-9]{5,15}$";
    private static final Pattern USERNAME_PATTERN = Pattern.compile(USERNAME_REGEX);

    public String registerUser(String username, String password, String confpass) {
        String now = new Timestamp(new Date().getTime()).toString();
        try {
            // DATA VALIDATION: null/empty check
            if (username == null || username.trim().isEmpty() ||
                password == null || password.isEmpty() ||
                confpass == null || confpass.isEmpty()) {
                db.addLogs("VALIDATION_FAIL",
                    username == null ? "UNKNOWN" : username,
                    "Empty field(s) on registration", now);
                return "All fields are required";
            }

            // DATA VALIDATION: username already taken
            if (db.userExists(username)) {
                db.addLogs("VALIDATION_FAIL", username, "Username already taken", now);
                return "Username already taken";
            }

            // DATA VALIDATION: passwords match
            if (!password.equals(confpass)) {
                db.addLogs("VALIDATION_FAIL", username, "Password confirmation mismatch", now);
                return "Passwords do not match!";
            }

            // DATA VALIDATION: username + password policy
            if (!USERNAME_PATTERN.matcher(username).matches() ||
                !PASSWORD_PATTERN.matcher(password).matches()) {
                db.addLogs("VALIDATION_FAIL", username,
                    "Invalid username or password policy not met", now);
                return "Invalid username or password";
            }

            // HASH with BCrypt
            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

            // SAVE TO DB
            db.addUser(username, hashedPassword);

            // LOG success
            db.addLogs("REGISTER", username, "User registered successfully", now);
            return "SUCCESS";

        } catch (Exception e) {
            // ERROR HANDLING: no stack trace exposed
            db.addLogs("ERROR",
                username == null ? "UNKNOWN" : username,
                "Registration failed due to unexpected error", now);
            return "Registration failed due to an error";
        }
    }
}