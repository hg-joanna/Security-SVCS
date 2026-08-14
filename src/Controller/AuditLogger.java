package Controller;

import Controller.SQLite;
import View.Frame;

public class AuditLogger {

    private SQLite sqlite;
    private Frame frame;

    public AuditLogger(SQLite sqlite, Frame frame) {
        this.sqlite = sqlite;
        this.frame = frame;
    }

    public String now() {
        return new java.sql.Timestamp(new java.util.Date().getTime()).toString();
    }

    public String actor() {
        if (frame != null && frame.main != null && frame.main.currentUser != null)
            return frame.main.currentUser.getUsername();
        return "UNKNOWN";
    }

    // For simple logs (MgmtProduct, MgmtHistory)
    public void log(String event, String desc) {
        try {
            sqlite.addLogs(event, actor(), desc, now());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    // For logs with a target user (MgmtUser, MgmtLogs)
    public void log(String event, String target, String desc) {
        try {
            sqlite.addLogs(event, actor() + "→" + target, desc, now());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }
}