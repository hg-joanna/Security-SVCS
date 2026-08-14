package Controller;

import Model.User;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.Timestamp;
import java.util.Date;

public class LoginController {

    private SQLite db = new SQLite();

    public User authenticate(String username, String password) {
        String now = new Timestamp(new Date().getTime()).toString();

        try {
            // CHECK USERNAME AND PASSWORD FIELD VALIDATION
            if (username.isEmpty() || password.isEmpty()) {
                db.addLogs("VALIDATION_FAIL", username.isEmpty() ? "UNKNOWN" : username, "Empty field(s) on login attempt", now);
                return null;
            }
            if (!username.matches("[a-zA-Z0-9_]+")) {
                db.addLogs("VALIDATION_FAIL", username, "Illegal characters in username on login", now);
                return null;
            }

            // ── AUTHENTICATION ───────────────────────────────────────
            User user = db.getUserByUsername(username);

            // Account not found or disabled
            if (user == null || user.getRole() == 1) {
                db.addLogs("LOGIN_FAIL", username, "Login failed - account not found or disabled", now);
                if (user != null) {
                    db.updateLastLogin(username, "FAILED", now);
                }
                return null;
            }

            if (password.length() > 100) {
                db.addLogs("VALIDATION_FAIL", username, "Input exceeds maximum length on login", now);
                incrementAttempts(user, username, now);
                return null;
            }
            if (password.length() < 8) {
                db.addLogs("VALIDATION_FAIL", username, "Input is below minimum length on login", now);
                incrementAttempts(user, username, now);
                return null;
            }
            
            // ── PASSWORD CHECK ───
            if (!BCrypt.checkpw(password, user.getPassword())) {
                incrementAttempts(user, username, now);
                return null;
            }

            // All checks passed
            return user;

        } catch (Exception e) {
            db.addLogs("SYSTEM_ERROR", username.isEmpty() ? "UNKNOWN" : username, "Unexpected error during login", now);
            return null;
        }
    }

    private void incrementAttempts(User user, String username, String now) {
        int attempts = user.getFailedAttempts() + 1;
        if (attempts >= 5) {
            db.lockUser(username);
            db.setUserLocked(username, 1, 1);
            db.addLogs("ACCOUNT_LOCKED", username, "Account locked after 5 failed attempts", now);
        } else {
            db.updateFailedAttempts(username, attempts);
            db.addLogs("LOGIN_FAIL", username, "Failed attempt (" + attempts + " of 5)", now);
        }
        db.updateLastLogin(username, "FAILED", now);
    }
}