package View;

import Controller.AuditLogger;
import Controller.AuthorizationService;
import Controller.PasswordUtil;
import Controller.SQLite;
import Model.User;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class MgmtUser extends javax.swing.JPanel {
    public SQLite sqlite;
    public Frame frame;
    public DefaultTableModel tableModel;
    private AuditLogger logger;

    public MgmtUser(SQLite sqlite) {
        initComponents();
        this.sqlite = sqlite;
        tableModel = (DefaultTableModel) table.getModel();
        table.getTableHeader().setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 14));
    }

    public void init() {

        if (frame != null && !AuthorizationService.isAuthorized(frame.main.currentUser, "VIEW_USERS")) {
             JOptionPane.showMessageDialog(this, "You are not authorized to view users.", 
                "Access Denied", JOptionPane.ERROR_MESSAGE);
            
            // Guard before using logger
            if (logger != null) {
                logger.log("AUTH_FAIL", "Unauthorized view users attempt");
            }

            // Redirect back to the proper home page based on role
            if (frame != null) {
                java.awt.EventQueue.invokeLater(() -> frame.mainNav());
            }

            return;
        }

        for (int nCtr = tableModel.getRowCount(); nCtr > 0; nCtr--)
            tableModel.removeRow(0);
        ArrayList<User> users = sqlite.getUsers();
        for (User u : users) {
            tableModel.addRow(new Object[] {
                    u.getUsername(),
                    "***", // NEVER display password hash in table
                    u.getRole(),
                    u.getLocked()
            });
        }
    }

    public void designer(JTextField component, String text) {
        component.setFont(new java.awt.Font("Tahoma", 0, 18));
        component.setBackground(new java.awt.Color(240, 240, 240));
        component.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        component.setBorder(javax.swing.BorderFactory.createTitledBorder(
                new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true),
                text, javax.swing.border.TitledBorder.CENTER,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new java.awt.Font("Tahoma", 0, 12)));
    }

    public void setFrame(Frame frame) {
        this.frame = frame;
        this.logger = new AuditLogger(sqlite, frame);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        editRoleBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        lockBtn = new javax.swing.JButton();
        chgpassBtn = new javax.swing.JButton();
        table.setFont(new java.awt.Font("SansSerif", 0, 14));
        table.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] { { null, null, null, null }, { null, null, null, null }, { null, null, null, null },
                        { null, null, null, null } },
                new String[] { "Username", "Password", "Role", "Locked" }) {
            boolean[] canEdit = new boolean[] { false, false, false, false };

            public boolean isCellEditable(int r, int c) {
                return canEdit[c];
            }
        });
        table.setRowHeight(24);
        table.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(table);
        if (table.getColumnModel().getColumnCount() > 0) {
            table.getColumnModel().getColumn(0).setPreferredWidth(160);
            table.getColumnModel().getColumn(1).setPreferredWidth(400);
            table.getColumnModel().getColumn(2).setPreferredWidth(100);
            table.getColumnModel().getColumn(3).setPreferredWidth(100);
        }
        editRoleBtn.setBackground(new java.awt.Color(255, 255, 255));
        editRoleBtn.setFont(new java.awt.Font("Tahoma", 1, 14));
        editRoleBtn.setText("EDIT ROLE");
        editRoleBtn.addActionListener(evt -> editRoleBtnActionPerformed(evt));
        deleteBtn.setBackground(new java.awt.Color(255, 255, 255));
        deleteBtn.setFont(new java.awt.Font("Tahoma", 1, 14));
        deleteBtn.setText("DELETE");
        deleteBtn.addActionListener(evt -> deleteBtnActionPerformed(evt));
        lockBtn.setBackground(new java.awt.Color(255, 255, 255));
        lockBtn.setFont(new java.awt.Font("Tahoma", 1, 14));
        lockBtn.setText("LOCK/UNLOCK");
        lockBtn.addActionListener(evt -> lockBtnActionPerformed(evt));
        chgpassBtn.setBackground(new java.awt.Color(255, 255, 255));
        chgpassBtn.setFont(new java.awt.Font("Tahoma", 1, 14));
        chgpassBtn.setText("CHANGE PASS");
        chgpassBtn.addActionListener(evt -> chgpassBtnActionPerformed(evt));
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup().addGap(0, 0, 0)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(editRoleBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGap(0, 0, 0)
                                                .addComponent(deleteBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGap(0, 0, 0)
                                                .addComponent(lockBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGap(0, 0, 0)
                                                .addComponent(chgpassBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addComponent(jScrollPane1))
                                .addGap(0, 0, 0)));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup().addGap(0, 0, 0)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 222, Short.MAX_VALUE)
                                .addGap(0, 0, 0)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(chgpassBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(deleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(editRoleBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lockBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))));
    }// </editor-fold>//GEN-END:initComponents

    // NEW
    private boolean reAuthenticate(String targetUser) {
        try {
            // ── RE-AUTHENTICATION ────────────
            JPasswordField adminPassFld = new JPasswordField();
            designer(adminPassFld, "YOUR CURRENT PASSWORD");
            int reauth = JOptionPane.showConfirmDialog(
                    null,
                    new Object[] { "Confirm your admin password to proceed:", adminPassFld },
                    "RE-AUTHENTICATE",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );
            if (reauth != JOptionPane.OK_OPTION) return false;

            String adminPass = new String(adminPassFld.getPassword()).trim();
            String actorUsername = logger.actor();
            if (actorUsername == null) {
                JOptionPane.showMessageDialog(this, "Session error. Please log in again.", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            User adminUser = sqlite.getUserByUsername(actorUsername);
            if (adminUser == null || !org.mindrot.jbcrypt.BCrypt.checkpw(adminPass, adminUser.getPassword())) {
                JOptionPane.showMessageDialog(this, "Authentication failed.", "Error", JOptionPane.ERROR_MESSAGE);
                logger.log("REAUTH_FAIL", targetUser, "Failed re-authentication before action");
                return false;
            }

            return true; // Success

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred during re-authentication.", "Error", JOptionPane.ERROR_MESSAGE);
            logger.log("SYSTEM_ERROR", targetUser, "Error during re-authentication");
            return false;
        }
}

    private void editRoleBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (table.getSelectedRow() < 0)
            return;
        String targetUser = (String) tableModel.getValueAt(table.getSelectedRow(), 0);
        try {

            if (!AuthorizationService.isAuthorized(frame.main.currentUser, "EDIT_ROLE")) {
                JOptionPane.showMessageDialog(this, "You are not authorized to edit user roles.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                logger.log("AUTH_FAIL", targetUser, "Unauthorized role edit attempt");
                return;
            }

            // ── RE-AUTHENTICATION ────────────
            // if (!reAuthenticate(targetUser)) return;

            int currentRole = (int) tableModel.getValueAt(table.getSelectedRow(), 2);
            if (currentRole < 1 || currentRole > 5) {
                JOptionPane.showMessageDialog(this, "An error occurred. Please try again.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
            String[] options = { "1-DISABLED", "2-CLIENT", "3-STAFF", "4-MANAGER", "5-ADMIN" };
            String result = (String) JOptionPane.showInputDialog(null,
                    "USER: " + targetUser, "EDIT USER ROLE",
                    JOptionPane.QUESTION_MESSAGE, null, options, options[currentRole - 1]);
            if (result == null)
                return;

            int newRole = Integer.parseInt(String.valueOf(result.charAt(0)));
            // Validate role range (2.3.2)
            if (newRole < 1 || newRole > 5) {
                JOptionPane.showMessageDialog(this, "Invalid role selection.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", targetUser, "Invalid role value on edit");
                return;
            }
            sqlite.updateUserRole(targetUser, newRole);
            if (newRole == 1) {
                // If role is set to DISABLED, also set locked flag
                sqlite.setUserLocked(targetUser, newRole, 1);
                logger.log("EDIT_ROLE", targetUser, "Role changed to DISABLED (1), account locked");
            } else {
                // If role is changed from DISABLED to something else, clear locked flag
                sqlite.setUserLocked(targetUser, newRole, 0);
                logger.log("EDIT_ROLE", targetUser, "Role changed to " + newRole);
            }
            init();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
            logger.log("SYSTEM_ERROR", targetUser, "Error during edit role");
        }
    }

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (table.getSelectedRow() < 0)
            return;
        String targetUser = (String) tableModel.getValueAt(table.getSelectedRow(), 0);
        try {

            if (!AuthorizationService.isAuthorized(frame.main.currentUser, "DELETE_USER")) {
                JOptionPane.showMessageDialog(this, "You are not authorized to delete users.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                logger.log("AUTH_FAIL", targetUser, "Unauthorized delete attempt");
                return;
            }

            // ── RE-AUTHENTICATION ────────────
            // if (!reAuthenticate(targetUser)) return;

            int confirm = JOptionPane.showConfirmDialog(null,
                    "Are you sure you want to delete " + targetUser + "?",
                    "DELETE USER", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION)
                return;

            sqlite.removeUser(targetUser);
            logger.log("DELETE_USER", targetUser, "User account deleted");
            init();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
            logger.log("SYSTEM_ERROR", targetUser, "Error during delete user");
        }
    }

    private void lockBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (table.getSelectedRow() < 0)
            return;
        String targetUser = (String) tableModel.getValueAt(table.getSelectedRow(), 0);
        try {

            if (!AuthorizationService.isAuthorized(frame.main.currentUser, "LOCK_USER")) {
                JOptionPane.showMessageDialog(this, "You are not authorized to lock/unlock users.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                logger.log("AUTH_FAIL", targetUser, "Unauthorized lock/unlock attempt");
                return;
            }

            // ── RE-AUTHENTICATION ────────────
            // if (!reAuthenticate(targetUser)) return;

            int lockedVal = Integer.parseInt(tableModel.getValueAt(table.getSelectedRow(), 3).toString());
            boolean isLocked = (lockedVal == 1);
            String action = isLocked ? "unlock" : "lock";

            int confirm = JOptionPane.showConfirmDialog(null,
                    "Are you sure you want to " + action + " " + targetUser + "?",
                    "LOCK/UNLOCK USER", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION)
                return;

            if (isLocked) {
                // Unlock: restore to Client (2), clear locked flag
                sqlite.setUserLocked(targetUser, 2, 0);
                logger.log("UNLOCK_USER", targetUser, "Account unlocked, role restored to 2 (Client)");
            } else {
                // Lock: disable (role 1), set locked flag
                sqlite.setUserLocked(targetUser, 1, 1);
                logger.log("LOCK_USER", targetUser, "Account manually locked by admin");
            }
            init();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
            logger.log("SYSTEM_ERROR", targetUser, "Error during lock/unlock");
        }
    }

    private void chgpassBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (table.getSelectedRow() < 0)
            return;

        String targetUser = (String) tableModel.getValueAt(table.getSelectedRow(), 0);
        try {

            if (!AuthorizationService.isAuthorized(frame.main.currentUser, "CHANGE_PASSWORD")) {
                JOptionPane.showMessageDialog(this, "You are not authorized to change passwords.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                logger.log("AUTH_FAIL", targetUser, "Unauthorized password change attempt");
                return;
            }

            // ── RE-AUTHENTICATION ────────────
            if (!reAuthenticate(targetUser)) return;

            // ── NEW PASSWORD DIALOG ──────────────────────────────
            JPasswordField newPassFld = new JPasswordField();
            JPasswordField confPassFld = new JPasswordField();
            designer(newPassFld, "NEW PASSWORD");
            designer(confPassFld, "CONFIRM PASSWORD");
            int result = JOptionPane.showConfirmDialog(null,
                    new Object[] { "Enter new password for " + targetUser + ":", newPassFld, confPassFld },
                    "CHANGE PASSWORD", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result != JOptionPane.OK_OPTION)
                return;

            String newPass = new String(newPassFld.getPassword());
            String confPass = new String(confPassFld.getPassword());

            // ── DATA VALIDATION ──────────────────────────────────
            if (newPass.isEmpty() || confPass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Password fields cannot be empty.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", targetUser, "Empty password field on change password");
                return;
            }
            if (newPass.length() < 8 || newPass.length() > 100) {
                JOptionPane.showMessageDialog(this, "Password must be between 8 and 100 characters.",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", targetUser, "Password length out of bounds on change password");
                return;
            }
            if (!newPass.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[^a-zA-Z0-9]).{8,}$")) {
                JOptionPane.showMessageDialog(this,
                        "Password must contain uppercase, lowercase, digit, and special character.",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", targetUser, "Password policy not met on change password");
                return;
            }
            if (!newPass.equals(confPass)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", targetUser, "Password mismatch on change password");
                return;
            }

            String hashed = PasswordUtil.hashPassword(newPass);
            sqlite.updateUserPassword(targetUser, hashed);
            logger.log("CHANGE_PASS", targetUser, "Password changed by admin");
            JOptionPane.showMessageDialog(this, "Password changed successfully.", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            init();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
            logger.log("SYSTEM_ERROR", targetUser, "Error during change password");
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton chgpassBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JButton editRoleBtn;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton lockBtn;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}