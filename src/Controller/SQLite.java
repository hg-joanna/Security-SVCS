package Controller;

import Model.History;
import Model.Logs;
import Model.Product;
import Model.User;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import org.mindrot.jbcrypt.BCrypt;

public class SQLite {

    public int DEBUG_MODE = 0;
    //String driverURL = "jdbc:sqlite:" + "database.db";
    String driverURL = "jdbc:sqlite:" + "database.db";

    // DATABASE CREATION AND DROPPING METHODS -----------------------------------------------

    public void createNewDatabase() {
        try (Connection conn = DriverManager.getConnection(driverURL)) {
            if (conn != null) {
                DatabaseMetaData meta = conn.getMetaData();
                System.out.println("Database database.db created.");
            }
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void createHistoryTable() {
        String sql = "CREATE TABLE IF NOT EXISTS history (\n"
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + " username TEXT NOT NULL,\n"
                + " name TEXT NOT NULL,\n"
                + " stock INTEGER DEFAULT 0,\n"
                + " price REAL DEFAULT 0,\n"
                + " timestamp TEXT NOT NULL\n"
                + ");";

        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table history in database.db created.");
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void createLogsTable() {
        String sql = "CREATE TABLE IF NOT EXISTS logs (\n"
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + " event TEXT NOT NULL,\n"
                + " username TEXT NOT NULL,\n"
                + " desc TEXT NOT NULL,\n"
                + " timestamp TEXT NOT NULL\n"
                + ");";

        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table logs in database.db created.");
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void createProductTable() {
        String sql = "CREATE TABLE IF NOT EXISTS product (\n"
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + " name TEXT NOT NULL UNIQUE,\n"
                + " stock INTEGER DEFAULT 0,\n"
                + " price REAL DEFAULT 0.00\n"
                + ");";

        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table product in database.db created.");
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void createUserTable() {
        String sql = "CREATE TABLE IF NOT EXISTS users (\n"
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + " username TEXT NOT NULL UNIQUE,\n"
                + " password TEXT NOT NULL,\n"
                + " role INTEGER DEFAULT 2,\n"
                + " locked INTEGER DEFAULT 0\n"
                + ");";

        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table users in database.db created.");
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void dropHistoryTable() {
        String sql = "DROP TABLE IF EXISTS history;";

        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table history in database.db dropped.");
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void dropLogsTable() {
        String sql = "DROP TABLE IF EXISTS logs;";

        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table logs in database.db dropped.");
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void dropProductTable() {
        String sql = "DROP TABLE IF EXISTS product;";

        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table product in database.db dropped.");
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void dropUserTable() {
        String sql = "DROP TABLE IF EXISTS users;";

        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table users in database.db dropped.");
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    // ----------------------------------------------------------------------------------------

    // public void addHistory(String username, String name, int stock, String timestamp) {
    //     String sql = "INSERT INTO history(username,name,stock,timestamp) VALUES('" + username + "','" + name + "','"
    //             + stock + "','" + timestamp + "')";
    //     try (Connection conn = DriverManager.getConnection(driverURL);
    //             Statement stmt = conn.createStatement()) {
    //         stmt.execute(sql);
    //     } catch (Exception ex) {
    //         System.out.print(ex);
    //     }
    // }

    public void addHistory(String username, String name, int stock, double price, String timestamp) {
        String sql = "INSERT INTO history(username,name,stock,price,timestamp) VALUES(?,?,?,?,?)";

        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, name);
            pstmt.setInt(3, stock);
            pstmt.setDouble(4, price);
            pstmt.setString(5, timestamp);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    // public void addProduct(String name, int stock, double price) {
    // String sql = "INSERT INTO product(name,stock,price) VALUES('" + name + "','"
    // + stock + "','" + price + "')";
    // try (Connection conn = DriverManager.getConnection(driverURL);
    // Statement stmt = conn.createStatement()){
    // stmt.execute(sql);
    // } catch (Exception ex) {
    // System.out.print(ex);
    // }
    // }

    public void addProduct(String name, int stock, double price) {
        String sql = "INSERT INTO product(name,stock,price) VALUES(?,?,?)";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setInt(2, stock);
            pstmt.setDouble(3, price);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void addUser(String username, String password) {
        String sql = "INSERT INTO users(username,password) VALUES(?,?)";

        try (Connection conn = DriverManager.getConnection(driverURL);
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            pstmt.executeUpdate();
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void addUser(String username, String password, int role) {
        String sql = "INSERT INTO users(username,password,role) VALUES(?,?,?)";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setInt(3, role);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public ArrayList<History> getHistory() {
        String sql = "SELECT id, username, name, stock, price, timestamp FROM history";
        ArrayList<History> histories = new ArrayList<History>();

        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                histories.add(new History(rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("name"),
                        rs.getInt("stock"),
                        rs.getDouble("price"),   
                        rs.getString("timestamp")));
            }
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
        return histories;
    }

    public ArrayList<History> getHistoryByUser(String username) {
        String sql = "SELECT id, username, name, stock, price, timestamp FROM history WHERE username = ?";
        ArrayList<History> histories = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                histories.add(new History(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("name"),
                        rs.getInt("stock"),
                        rs.getDouble("price"),     
                        rs.getString("timestamp")
                ));
            }
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
        return histories;
    }

    public ArrayList<Logs> getLogs() {
        String sql = "SELECT id, event, username, desc, timestamp FROM logs";
        ArrayList<Logs> logs = new ArrayList<Logs>();

        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                logs.add(new Logs(rs.getInt("id"),
                        rs.getString("event"),
                        rs.getString("username"),
                        rs.getString("desc"),
                        rs.getString("timestamp")));
            }
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
        return logs;
    }

    public ArrayList<Product> getProduct() {
        String sql = "SELECT id, name, stock, price FROM product";
        ArrayList<Product> products = new ArrayList<Product>();

        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                products.add(new Product(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("stock"),
                        rs.getFloat("price")));
            }
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
        return products;
    }

    public ArrayList<User> getUsers() {
        String sql = "SELECT id, username, password, role, locked FROM users";
        ArrayList<User> users = new ArrayList<User>();

        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                users.add(new User(rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getInt("role"),
                        rs.getInt("locked")));
            }
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
        return users;
    }

    // public void removeUser(String username) {
    // String sql = "DELETE FROM users WHERE username='" + username + "';";
    // try (Connection conn = DriverManager.getConnection(driverURL);
    // Statement stmt = conn.createStatement()) {
    // stmt.execute(sql);
    // System.out.println("User " + username + " has been deleted.");
    // } catch (Exception ex) {
    // System.out.print(ex);
    // }
    // }

    public void removeUser(String username) {
        String sql = "DELETE FROM users WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public Product getProduct(String name) {
        String sql = "SELECT name, stock, price FROM product WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Product(rs.getString("name"), rs.getInt("stock"), rs.getFloat("price"));
            }
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
        return null;
    }

    // DB MIGRATION: Add security columns if they don't exist yet
    public void migrateUserTable() {
        try (Connection conn = DriverManager.getConnection(driverURL);
                Statement stmt = conn.createStatement()) {
            try {
                stmt.execute("ALTER TABLE users ADD COLUMN failed_attempts INTEGER DEFAULT 0");
            } catch (Exception e) {
            }
            try {
                stmt.execute("ALTER TABLE users ADD COLUMN last_login TEXT");
            } catch (Exception e) {
            }
            try {
                stmt.execute("ALTER TABLE users ADD COLUMN last_login_status TEXT");
            } catch (Exception e) {
            }
        } catch (Exception ex) {
            // Silent - columns may already exist
            // System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    // Get single user by username (for login)
    public User getUserByUsername(String username) {
        String sql = "SELECT id, username, password, role, locked, failed_attempts, last_login, last_login_status FROM users WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getInt("role"),
                        rs.getInt("locked"),
                        rs.getInt("failed_attempts"),
                        rs.getString("last_login"),
                        rs.getString("last_login_status"));
            }
        } catch (Exception ex) {
            // Silent fail - no internal info exposed
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
        return null;
    }

    // Brute Force: increment failed attempts counter
    public void updateFailedAttempts(String username, int attempts) {
        String sql = "UPDATE users SET failed_attempts = ? WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, attempts);
            pstmt.setString(2, username);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    // Brute Force: lock account (set role = 1 / Disabled)
    public void lockUser(String username) {
        String sql = "UPDATE users SET role = 1, failed_attempts = 0 WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    // Brute Force: reset counter on successful login
    public void resetFailedAttempts(String username) {
        String sql = "UPDATE users SET failed_attempts = 0 WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    // Last Login: store timestamp + status after each attempt
    public void updateLastLogin(String username, String status, String timestamp) {
        String sql = "UPDATE users SET last_login = ?, last_login_status = ? WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, timestamp);
            pstmt.setString(2, status);
            pstmt.setString(3, username);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    // Last Login: retrieve formatted last login message
    public String getLastLoginMessage(String username) {
        String sql = "SELECT last_login, last_login_status FROM users WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                String lastLogin = rs.getString("last_login");
                String status = rs.getString("last_login_status");
                if (lastLogin != null && status != null) {
                    return lastLogin + "  [" + status + "]";
                }
            }
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
        return null;
    }

    // public void addLogs(String event, String username, String desc, String
    // timestamp) {
    // String sql = "INSERT INTO logs(event,username,desc,timestamp) VALUES('" +
    // event + "','" + username + "','" + desc + "','" + timestamp + "')";
    // try (Connection conn = DriverManager.getConnection(driverURL);
    // Statement stmt = conn.createStatement()){
    // stmt.execute(sql);
    // } catch (Exception ex) {
    // System.out.print(ex);
    // }
    // }

    public void addLogs(String event, String username, String desc, String timestamp) {
        String sql = "INSERT INTO logs(event,username,desc,timestamp) VALUES(?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, event);
            pstmt.setString(2, username);
            pstmt.setString(3, desc);
            pstmt.setString(4, timestamp);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void updateUserRole(String username, int role) {
        String sql = "UPDATE users SET role = ? WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, role);
            pstmt.setString(2, username);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void setUserLocked(String username, int role, int locked) {
        String sql = "UPDATE users SET role = ?, locked = ? WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, role);
            pstmt.setInt(2, locked);
            pstmt.setString(3, username);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void updateUserPassword(String username, String hashedPassword) {
        String sql = "UPDATE users SET password = ? WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, hashedPassword);
            pstmt.setString(2, username);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void updateProduct(String oldName, String newName, int stock, double price) {
        String sql = "UPDATE product SET name = ?, stock = ?, price = ? WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newName);
            pstmt.setInt(2, stock);
            pstmt.setDouble(3, price);
            pstmt.setString(4, oldName);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public void removeProduct(String name) {
        String sql = "DELETE FROM product WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public boolean purchaseProduct(String username, String productName, int qty, String timestamp) {
        Product product = getProduct(productName);
        if (product == null || product.getStock() < qty)
            return false;

        double price = product.getPrice();

        String updateSql = "UPDATE product SET stock = stock - ? WHERE name = ? AND stock >= ?";
        String historySql = "INSERT INTO history(username,name,stock,price,timestamp) VALUES(?,?,?,?,?)";

        try (Connection conn = DriverManager.getConnection(driverURL)) {
            conn.setAutoCommit(false);
            try (PreparedStatement u = conn.prepareStatement(updateSql);
                PreparedStatement h = conn.prepareStatement(historySql)) {

                // Update stock
                u.setInt(1, qty);
                u.setString(2, productName);
                u.setInt(3, qty);
                u.executeUpdate();

                // Insert into history WITH price
                h.setString(1, username);
                h.setString(2, productName);
                h.setInt(3, qty);
                h.setDouble(4, price);
                h.setString(5, timestamp);
                h.executeUpdate();

                conn.commit();
                return true;
            } catch (Exception ex) {
                conn.rollback();
                return false;
            }
        } catch (Exception ex) {
            return false;
        }
    }

    public void clearLogs() {
        String sql = "DELETE FROM logs";
        
        try (Connection conn = DriverManager.getConnection(driverURL);
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.executeUpdate();
            
        } catch (Exception ex) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
    }

    public ArrayList<History> searchHistory(String query) {
        String sql = "SELECT id, username, name, stock, price, timestamp FROM history WHERE username LIKE ? OR name LIKE ?";
        ArrayList<History> histories = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + query + "%");
            pstmt.setString(2, "%" + query + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                histories.add(new History(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("name"),
                        rs.getInt("stock"),
                        rs.getDouble("price"),     
                        rs.getString("timestamp")
                ));
            }
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
        return histories;
    }

    public ArrayList<History> searchHistoryByUser(String query, String username) {
        String sql = "SELECT id, username, name, stock, price, timestamp FROM history WHERE username = ? AND (username LIKE ? OR name LIKE ?)";
        ArrayList<History> histories = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(driverURL);
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, "%" + query + "%");
            pstmt.setString(3, "%" + query + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                histories.add(new History(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("name"),
                        rs.getInt("stock"),
                        rs.getDouble("price"),     
                        rs.getString("timestamp")
                ));
            }
        } catch (Exception ex) {
            // System.out.print(ex);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
        }
        return histories;
    }

    // check if user exists - used for registration to prevent duplicates
    public boolean userExists(String username) {
        String sql = "SELECT 1 FROM users WHERE username = ? LIMIT 1";
        
        try (Connection conn = DriverManager.getConnection(driverURL);
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            return rs.next(); // true if user exists

        } catch (Exception e) {
            // System.out.print(e);
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user
            return false;
        }
    }

    // ADDITIONAL METHOD (for reset database)
    public void resetDatabase() {

        try {
            // Drop tables if they exist
            dropHistoryTable();
            dropLogsTable();
            dropProductTable();
            dropUserTable();
            
            // Recreate tables
            createHistoryTable();
            createLogsTable();
            createProductTable();
            createUserTable();
            
            // Add sample data
            addHistory("admin", "Antivirus", 1, 500.0, "2019-04-03 14:30:00.000");
            addHistory("manager", "Firewall", 1, 1000.0, "2019-04-03 14:30:01.000");
            addHistory("staff", "Scanner", 1, 100.0, "2019-04-03 14:30:02.000");

            addLogs("NOTICE", "admin", "User creation successful", new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date()));
            addLogs("NOTICE", "manager", "User creation successful", new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date()));
            addLogs("NOTICE", "staff", "User creation successful", new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date()));
            
            addLogs("NOTICE", "client1", "User creation successful", new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date()));
            addLogs("NOTICE", "client2", "User creation successful", new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date()));
            
            addLogs("NOTICE", "websiteAdmin", "User creation successful", new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date()));
            addLogs("NOTICE", "internalStaff", "User creation successful", new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date()));
            addLogs("NOTICE", "customer", "User creation successful", new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date()));
            addLogs("NOTICE", "locked1", "User creation successful", new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date()));

            addProduct("Antivirus", 5, 500.0);
            addProduct("Firewall", 3, 1000.0);
            addProduct("Scanner", 10, 100.0);

            // provided sample users
            addUser("admin",    BCrypt.hashpw("Admin@1234", BCrypt.gensalt()),5);
            addUser("manager",  BCrypt.hashpw("Manager@1234", BCrypt.gensalt()), 4);
            addUser("staff",    BCrypt.hashpw("Staff@1234", BCrypt.gensalt()), 3);
            addUser("client1",  BCrypt.hashpw("Client1@1234", BCrypt.gensalt()), 2);
            addUser("client2",  BCrypt.hashpw("Client2@1234", BCrypt.gensalt()), 2);

            // additional users for demo (checklist 1.1)
            addUser("websiteAdmin",    BCrypt.hashpw("WebsiteAdmin@1234", BCrypt.gensalt()),5);
            addUser("internalStaff",          BCrypt.hashpw("InternalStaff@1234", BCrypt.gensalt()),3);
            addUser("customer",         BCrypt.hashpw("Customer@1234", BCrypt.gensalt()),2);
            
            addUser("locked1",      BCrypt.hashpw("Locked1@1234", BCrypt.gensalt()), 1);
            setUserLocked("locked1", 1, 1);

            System.out.println("Database has been reset successfully!");

        } catch (Exception e) {
            System.out.println("An unexpected error occurred. Please contact support."); // generic message for user 
        }
    }
}