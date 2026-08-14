package View;

import Controller.Main;
import Controller.RegistrationController;
import Model.User;
import java.awt.CardLayout;
import java.sql.Timestamp;
import java.util.Date;

import javax.swing.JOptionPane;
import javax.swing.WindowConstants;

public class Frame extends javax.swing.JFrame {

    public Frame() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        Container = new javax.swing.JPanel();
        HomePnl = new javax.swing.JPanel();
        Content = new javax.swing.JPanel();
        Navigation = new javax.swing.JPanel();
        adminBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        managerBtn = new javax.swing.JButton();
        staffBtn = new javax.swing.JButton();
        clientBtn = new javax.swing.JButton();
        logoutBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(153, 153, 153));
        setMinimumSize(new java.awt.Dimension(800, 450));

        HomePnl.setBackground(new java.awt.Color(102, 102, 102));
        HomePnl.setPreferredSize(new java.awt.Dimension(801, 500));

        javax.swing.GroupLayout ContentLayout = new javax.swing.GroupLayout(Content);
        Content.setLayout(ContentLayout);
        ContentLayout.setHorizontalGroup(
                ContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 544, Short.MAX_VALUE));
        ContentLayout.setVerticalGroup(
                ContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 0, Short.MAX_VALUE));

        Navigation.setBackground(new java.awt.Color(204, 204, 204));

        adminBtn.setBackground(new java.awt.Color(250, 250, 250));
        adminBtn.setFont(new java.awt.Font("Tahoma", 1, 18));
        adminBtn.setText("Admin Home");
        adminBtn.setFocusable(false);
        adminBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminBtnActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("SECURITY Svcs");
        jLabel1.setToolTipText("");

        managerBtn.setBackground(new java.awt.Color(250, 250, 250));
        managerBtn.setFont(new java.awt.Font("Tahoma", 1, 18));
        managerBtn.setText("Manager Home");
        managerBtn.setFocusable(false);
        managerBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                managerBtnActionPerformed(evt);
            }
        });

        staffBtn.setBackground(new java.awt.Color(250, 250, 250));
        staffBtn.setFont(new java.awt.Font("Tahoma", 1, 18));
        staffBtn.setText("Staff Home");
        staffBtn.setFocusable(false);
        staffBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                staffBtnActionPerformed(evt);
            }
        });

        clientBtn.setBackground(new java.awt.Color(250, 250, 250));
        clientBtn.setFont(new java.awt.Font("Tahoma", 1, 18));
        clientBtn.setText("Client Home");
        clientBtn.setFocusable(false);
        clientBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clientBtnActionPerformed(evt);
            }
        });

        logoutBtn.setBackground(new java.awt.Color(250, 250, 250));
        logoutBtn.setFont(new java.awt.Font("Tahoma", 1, 18));
        logoutBtn.setText("LOGOUT");
        logoutBtn.setFocusable(false);
        logoutBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout NavigationLayout = new javax.swing.GroupLayout(Navigation);
        Navigation.setLayout(NavigationLayout);
        NavigationLayout.setHorizontalGroup(
                NavigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(NavigationLayout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(
                                        NavigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(adminBtn, javax.swing.GroupLayout.Alignment.TRAILING,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, 226, Short.MAX_VALUE)
                                                .addComponent(managerBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(staffBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(clientBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(logoutBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addContainerGap()));
        NavigationLayout.setVerticalGroup(
                NavigationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(NavigationLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 46,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(adminBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 50,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(managerBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 50,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(staffBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 50,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(clientBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 50,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 139,
                                        Short.MAX_VALUE)
                                .addComponent(logoutBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 50,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap()));

        javax.swing.GroupLayout HomePnlLayout = new javax.swing.GroupLayout(HomePnl);
        HomePnl.setLayout(HomePnlLayout);
        HomePnlLayout.setHorizontalGroup(
                HomePnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HomePnlLayout.createSequentialGroup()
                                .addComponent(Navigation, javax.swing.GroupLayout.PREFERRED_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Content, javax.swing.GroupLayout.DEFAULT_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        HomePnlLayout.setVerticalGroup(
                HomePnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(Content, javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Navigation, javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));

        javax.swing.GroupLayout ContainerLayout = new javax.swing.GroupLayout(Container);
        Container.setLayout(ContainerLayout);
        ContainerLayout.setHorizontalGroup(
                ContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 980, Short.MAX_VALUE)
                        .addGroup(ContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(HomePnl, javax.swing.GroupLayout.DEFAULT_SIZE, 980, Short.MAX_VALUE)));
        ContainerLayout.setVerticalGroup(
                ContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 500, Short.MAX_VALUE)
                        .addGroup(ContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(HomePnl, javax.swing.GroupLayout.Alignment.TRAILING,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
                                        Short.MAX_VALUE)));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(Container, javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(Container, javax.swing.GroupLayout.DEFAULT_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    // ── NAVIGATION BUTTON HANDLERS (with authorization logging) ──
    private void adminBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (checkAccess(5, "Admin Home")) {
            adminHomePnl.showPnl("home");
            contentView.show(Content, "adminHomePnl");
        }
    }

    private void managerBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (checkAccess(4, "Manager Home")) {
            managerHomePnl.showPnl("home");
            contentView.show(Content, "managerHomePnl");
        }
    }

    private void staffBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (checkAccess(3, "Staff Home")) {
            staffHomePnl.showPnl("home");
            contentView.show(Content, "staffHomePnl");
        }
    }

    private void clientBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (checkAccess(2, "Client Home")) {
            clientHomePnl.showPnl("home");
            contentView.show(Content, "clientHomePnl");
        }
    }

    private void logoutBtnActionPerformed(java.awt.event.ActionEvent evt) {
        // Clear session on logout
        main.currentUser = null;
        frameView.show(Container, "loginPnl");
    }

    // ── FIELDS ───────────────────────────────────────────────────
    public Main main;
    public Login loginPnl = new Login();
    public Register registerPnl = new Register();

    private AdminHome adminHomePnl = new AdminHome();
    private ManagerHome managerHomePnl = new ManagerHome();
    private StaffHome staffHomePnl = new StaffHome();
    private ClientHome clientHomePnl = new ClientHome();

    private CardLayout contentView = new CardLayout();
    private CardLayout frameView = new CardLayout();

    // ── INIT ─────────────────────────────────────────────────────
    public void init(Main controller) {
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setTitle("CSSECDV - SECURITY Svcs");
        this.setLocationRelativeTo(null);

        this.main = controller;
        loginPnl.frame = this;
        registerPnl.frame = this;

        // adminHomePnl.init(main.sqlite);
        //adminHomePnl.setFrame(this);
        // clientHomePnl.init(main.sqlite);
        // managerHomePnl.init(main.sqlite);
        // staffHomePnl.init(main.sqlite);

        Container.setLayout(frameView);
        Container.add(loginPnl, "loginPnl");
        Container.add(registerPnl, "registerPnl");
        Container.add(HomePnl, "homePnl");
        frameView.show(Container, "loginPnl");

        Content.setLayout(contentView);
        Content.add(adminHomePnl, "adminHomePnl");
        Content.add(managerHomePnl, "managerHomePnl");
        Content.add(staffHomePnl, "staffHomePnl");
        Content.add(clientHomePnl, "clientHomePnl");

        this.setVisible(true);
    }

    // ── NAVIGATION ───────────────────────────────────────────────
    public void mainNav() {
        try {

            // for demo purposes, simulate error by uncommenting the line below to test failsafe error handling and secure failure (checklist 2.4.4)
            // if (true) throw new RuntimeException();

            User user = main.currentUser;
            if (user == null) {
                // Fail securely — no session, back to login
                frameView.show(Container, "loginPnl");
                return;
            }

            // COMMENT OUT TO ENABLE ALL BUTTONS FOR TESTING ROLE-BASED ACCESS CONTROL (checkAccess method)
            // Show only the button the user's role is allowed to use (checklist 2.2.2,
            // 2.2.4)
            adminBtn.setVisible(user.getRole() == 5);
            managerBtn.setVisible(user.getRole() == 4);
            staffBtn.setVisible(user.getRole() == 3);
            clientBtn.setVisible(user.getRole() == 2);

            // Auto-navigate to the correct home panel based on role (checklist 2.2.4)
            frameView.show(Container, "homePnl");
            switch (user.getRole()) {
                case 5:
                    adminHomePnl.init(main.sqlite);
                    adminHomePnl.setFrame(this);
                    adminHomePnl.showPnl("home");
                    contentView.show(Content, "adminHomePnl");
                    break;
                case 4:
                    managerHomePnl.init(main.sqlite);
                    managerHomePnl.setFrame(this);
                    managerHomePnl.showPnl("home");
                    contentView.show(Content, "managerHomePnl");
                    break;
                case 3:
                    staffHomePnl.init(main.sqlite);
                    staffHomePnl.setFrame(this);
                    staffHomePnl.showPnl("home");
                    contentView.show(Content, "staffHomePnl");
                    break;
                case 2:
                    clientHomePnl.init(main.sqlite, main.currentUser.getUsername());
                    clientHomePnl.setFrame(this);
                    clientHomePnl.showPnl("home");
                    contentView.show(Content, "clientHomePnl");
                    break;
                default:
                    // Unknown role — fail securely, back to login
                    main.currentUser = null;
                    frameView.show(Container, "loginPnl");
                    break;
            }
        } catch (Exception e) {
            // ERROR HANDLING: failsafe redirect (checklist 2.4.4)
            JOptionPane.showMessageDialog(this, "An unexpected error occurred. Access denied.",
            "Error", JOptionPane.ERROR_MESSAGE);
            main.currentUser = null;
            frameView.show(Container, "loginPnl");
        }
    }

    public void loginNav() {
        frameView.show(Container, "loginPnl");
    }

    public void registerNav() {
        frameView.show(Container, "registerPnl");
    }
    
    // changed to string to return specific error messages instead of just true/false
    public String registerAction(String username, String password, String confpass){
        // main.sqlite.addUser(username, password);
        
        RegistrationController rc = new RegistrationController();
        String result = rc.registerUser(username, password, confpass);

        if (result.equals("SUCCESS")) {
            System.out.println("Registration successful!");
            return "Registration successful!";
        } else {
            System.out.println("Registration failed!");
            return result; // specific error message
        }
    }

    // ── ACCESS CONTROL HELPER ────────────────────────────────────
    // Checks if current user has required role; logs violation if not (checklist
    // 2.5.4)
    private boolean checkAccess(int requiredRole, String resource) {
        try {
            User user = main.currentUser;
            if (user == null || user.getRole() != requiredRole) {
                String now = new Timestamp(new Date().getTime()).toString();
                String who = (user != null) ? user.getUsername() : "UNKNOWN";
                int actualRole = (user != null) ? user.getRole() : -1;

                JOptionPane.showMessageDialog(this, "Unauthorized access.", 
                "Access Denied", JOptionPane.ERROR_MESSAGE);
                main.sqlite.addLogs(
                        "ACCESS_VIOLATION", who,
                        "Unauthorized access attempt to [" + resource + "] by Role " + actualRole,
                        now);
                return false;
            }
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred. Access denied.",
            "Error", JOptionPane.ERROR_MESSAGE);
            return false; // Fail securely
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Container;
    private javax.swing.JPanel Content;
    private javax.swing.JPanel HomePnl;
    private javax.swing.JPanel Navigation;
    private javax.swing.JButton adminBtn;
    private javax.swing.JButton clientBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton logoutBtn;
    private javax.swing.JButton managerBtn;
    private javax.swing.JButton staffBtn;
    // End of variables declaration//GEN-END:variables
}