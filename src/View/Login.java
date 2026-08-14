package View;

import Controller.PasswordUtil;
import Model.User;
import java.sql.Timestamp;
import java.util.Date;
import javax.swing.JOptionPane;
import org.mindrot.jbcrypt.BCrypt;

public class Login extends javax.swing.JPanel {
    public Frame frame;

    public Login() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        usernameFld = new javax.swing.JTextField();
        passwordFld = new javax.swing.JPasswordField(); // CHANGED: JTextField → JPasswordField
        registerBtn = new javax.swing.JButton();
        loginBtn = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 48));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("SECURITY Svcs");
        jLabel1.setToolTipText("");

        usernameFld.setBackground(new java.awt.Color(240, 240, 240));
        usernameFld.setFont(new java.awt.Font("Tahoma", 0, 18));
        usernameFld.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        usernameFld.setBorder(javax.swing.BorderFactory.createTitledBorder(
                new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true), "USERNAME",
                javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new java.awt.Font("Tahoma", 0, 12)));

        passwordFld.setBackground(new java.awt.Color(240, 240, 240));
        passwordFld.setFont(new java.awt.Font("Tahoma", 0, 18));
        passwordFld.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        passwordFld.setBorder(javax.swing.BorderFactory.createTitledBorder(
                new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true), "PASSWORD",
                javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new java.awt.Font("Tahoma", 0, 12)));

        registerBtn.setFont(new java.awt.Font("Tahoma", 1, 24));
        registerBtn.setText("REGISTER");
        registerBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerBtnActionPerformed(evt);
            }
        });

        loginBtn.setFont(new java.awt.Font("Tahoma", 1, 24));
        loginBtn.setText("LOGIN");
        loginBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addContainerGap(200, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(registerBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(loginBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 178,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(usernameFld)
                                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(passwordFld, javax.swing.GroupLayout.Alignment.LEADING))
                                .addContainerGap(200, Short.MAX_VALUE)));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap(88, Short.MAX_VALUE)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 46,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(50, 50, 50)
                                .addComponent(usernameFld, javax.swing.GroupLayout.PREFERRED_SIZE, 59,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(passwordFld, javax.swing.GroupLayout.PREFERRED_SIZE, 59,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(registerBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 52,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(loginBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 52,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(126, Short.MAX_VALUE)));
    }// </editor-fold>//GEN-END:initComponents

    // private void loginBtnActionPerformed(java.awt.event.ActionEvent evt) {
    //     String username = usernameFld.getText().trim();
    //     String password = new String(passwordFld.getPassword()).trim();
    //     String now = new Timestamp(new Date().getTime()).toString();

    //     // ── DATA VALIDATION ─────────────────────────────────────
    //     if (username.isEmpty() || password.isEmpty()) {
    //         JOptionPane.showMessageDialog(this, "Invalid username and/or password.", "Login Failed",
    //                 JOptionPane.ERROR_MESSAGE);
    //         logEvent("VALIDATION_FAIL", username.isEmpty() ? "UNKNOWN" : username, "Empty field(s) on login attempt",
    //                 now);
    //         return;
    //     }
    //     if (password.length() > 100) {
    //         JOptionPane.showMessageDialog(this, "Invalid username and/or password.", "Login Failed",
    //                 JOptionPane.ERROR_MESSAGE);
    //         logEvent("VALIDATION_FAIL", username, "Input exceeds maximum length on login", now);
    //         return;
    //     }
    //     if (password.length() < 8) {
    //         JOptionPane.showMessageDialog(this, "Invalid username and/or password.", "Login Failed",
    //                 JOptionPane.ERROR_MESSAGE);
    //         logEvent("VALIDATION_FAIL", username, "Input is below minimum length on login", now);
    //         return;
    //     }
    //     if (!username.matches("[a-zA-Z0-9_]+")) {
    //         JOptionPane.showMessageDialog(this, "Invalid username and/or password.", "Login Failed",
    //                 JOptionPane.ERROR_MESSAGE);
    //         logEvent("VALIDATION_FAIL", username, "Illegal characters in username on login", now);
    //         return;
    //     }

    //     // ── AUTHENTICATION ───────────────────────────────────────
    //     try {
    //         User user = frame.main.sqlite.getUserByUsername(username);

    //         // Account not found or disabled — same generic message (no enumeration)
    //         if (user == null || user.getRole() == 1) {
    //             JOptionPane.showMessageDialog(this, "Invalid username and/or password.", "Login Failed",
    //                     JOptionPane.ERROR_MESSAGE);
    //             logEvent("LOGIN_FAIL", username, "Login failed - account not found or disabled", now);
    //             if (user != null)
    //                 frame.main.sqlite.updateLastLogin(username, "FAILED", now);
    //             return;
    //         }

    //         // Wrong password
    //         if (!org.mindrot.jbcrypt.BCrypt.checkpw(password, user.getPassword())) {
    //             int attempts = user.getFailedAttempts() + 1;
    //             if (attempts >= 5) {
    //                 frame.main.sqlite.lockUser(username);
    //                 logEvent("ACCOUNT_LOCKED", username, "Account locked after 5 consecutive failed attempts", now);
    //             } else {
    //                 frame.main.sqlite.updateFailedAttempts(username, attempts);
    //                 logEvent("LOGIN_FAIL", username, "Failed login attempt (" + attempts + " of 5)", now);
    //             }
    //             JOptionPane.showMessageDialog(this, "Invalid username and/or password.", "Login Failed",
    //                     JOptionPane.ERROR_MESSAGE);
    //             frame.main.sqlite.updateLastLogin(username, "FAILED", now);
    //             return;
    //         }

    //         // ── SUCCESSFUL LOGIN ─────────────────────────────────
    //         // Grab last login BEFORE overwriting it
    //         String lastLoginMsg = frame.main.sqlite.getLastLoginMessage(username);

    //         frame.main.sqlite.resetFailedAttempts(username);
    //         frame.main.sqlite.updateLastLogin(username, "SUCCESS", now);
    //         logEvent("LOGIN_SUCCESS", username, "User successfully authenticated", now);

    //         // Store session
    //         frame.main.currentUser = user;

    //         // Show last login info (checklist 2.1.9)
    //         if (lastLoginMsg != null && !lastLoginMsg.isEmpty()) {
    //             JOptionPane.showMessageDialog(this,
    //                     "Welcome, " + username + "!\n\nLast login: " + lastLoginMsg,
    //                     "Login Successful", JOptionPane.INFORMATION_MESSAGE);
    //         }

    //         frame.mainNav();

    //     } catch (Exception e) {
    //         // ERROR HANDLING: never expose stack trace or internals
    //         JOptionPane.showMessageDialog(this, "An unexpected error occurred. Please try again.", "Error",
    //                 JOptionPane.ERROR_MESSAGE);
    //         logEvent("SYSTEM_ERROR", username, "Unexpected error during login", now);
    //     }
    // }


    private void loginBtnActionPerformed(java.awt.event.ActionEvent evt) {
        String username = usernameFld.getText().trim();
        String password = new String(passwordFld.getPassword()).trim();
        String now = new Timestamp(new Date().getTime()).toString();

        // Pass credentials to the controller for validation and authentication
        Controller.LoginController loginController = new Controller.LoginController();
        User user = loginController.authenticate(username, password);

        // If user is null, ONE of the validation or auth tests failed in the controller
        if (user == null) {
            // Generic message for all failures (prevents enumeration), while controller handled specific DB logs
            JOptionPane.showMessageDialog(this, "Invalid username and/or password.", "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ── SUCCESSFUL LOGIN ─────────────────────────────────
        try {
            // Grab last login BEFORE overwriting it
            String lastLoginMsg = frame.main.sqlite.getLastLoginMessage(username);

            frame.main.sqlite.resetFailedAttempts(username);
            frame.main.sqlite.updateLastLogin(username, "SUCCESS", now);
            logEvent("LOGIN_SUCCESS", username, "User successfully authenticated", now);

            // Store session
            frame.main.currentUser = user;

            // Show last login info (checklist 2.1.9)
            if (lastLoginMsg != null && !lastLoginMsg.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Welcome, " + username + "!\n\nLast login: " + lastLoginMsg,
                        "Login Successful", JOptionPane.INFORMATION_MESSAGE);
            }

            usernameFld.setText("");
            passwordFld.setText("");
            frame.mainNav();

        } catch (Exception e) {
            // ERROR HANDLING: never expose stack trace or internals
            JOptionPane.showMessageDialog(this, "An unexpected error occurred. Please try again.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            logEvent("SYSTEM_ERROR", username, "Unexpected error handling successful login", now);
        }
    }

    private void registerBtnActionPerformed(java.awt.event.ActionEvent evt) {
        frame.registerNav();
    }

    // Helper: write to logs table safely
    private void logEvent(String event, String username, String desc, String timestamp) {
        try {
            frame.main.sqlite.addLogs(event, username, desc, timestamp);
        } catch (Exception e) {
            // Silent — logging must never crash the app
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton loginBtn;
    private javax.swing.JPasswordField passwordFld; // CHANGED
    private javax.swing.JButton registerBtn;
    private javax.swing.JTextField usernameFld;
    // End of variables declaration//GEN-END:variables
}