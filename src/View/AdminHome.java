package View;

import Controller.SQLite;
import java.awt.CardLayout;
import java.awt.Color;

public class AdminHome extends javax.swing.JPanel {
    public Frame frame;
    public MgmtHistory mgmtHistory;
    public MgmtLogs mgmtLogs;
    public MgmtProduct mgmtProduct;
    public MgmtUser mgmtUser;

    private CardLayout contentView = new CardLayout();

    public AdminHome() {
        initComponents();
    }

    public void init(SQLite sqlite) {
        mgmtLogs = new MgmtLogs(sqlite);
        mgmtUser = new MgmtUser(sqlite);
        mgmtHistory = new MgmtHistory(sqlite);
        mgmtProduct = new MgmtProduct(sqlite);

        Content.setLayout(contentView);
        Content.add(new Home("WELCOME ADMIN!", new java.awt.Color(51, 153, 255)), "home");
        Content.add(this.mgmtUser, "mgmtUser");
        Content.add(this.mgmtLogs, "mgmtLogs");
        Content.add(this.mgmtHistory, "mgmtHistory");
        Content.add(this.mgmtProduct, "mgmtProduct");

        // UNCOMMENT TO DISABLE BUTTONS || COMMENT ALL TO ENABLE ALL AND TEST ROLE-BASED ACCESS CONTROL
        historyBtn.setVisible(false);  // Admin cannot manage history
        productsBtn.setVisible(false); // Admin cannot manage products
        
        // usersBtn.setVisible(false);
        // logsBtn.setVisible(false);
    }

    // Called from Frame after init() so sub-panels are already created
    public void setFrame(Frame frame) {
        this.frame = frame;
        if (mgmtUser != null) mgmtUser.setFrame(frame);
        if (mgmtLogs != null) mgmtLogs.setFrame(frame);

        // for debugging purposes, we can set a frame for all panels || uncomment along with the buttons above if needed for testing
        // if (mgmtHistory != null) mgmtHistory.setFrame(frame);
        // if (mgmtProduct != null) mgmtProduct.setFrame(frame);
    }

    public void showPnl(String panelName) {
        contentView.show(Content, panelName);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        usersBtn = new javax.swing.JButton();
        productsBtn = new javax.swing.JButton();
        Content = new javax.swing.JPanel();
        historyBtn = new javax.swing.JButton();
        logsBtn = new javax.swing.JButton();
        setBackground(new java.awt.Color(51, 153, 255));
        usersBtn.setBackground(new java.awt.Color(255, 255, 255));
        usersBtn.setFont(new java.awt.Font("Tahoma", 1, 14));
        usersBtn.setText("USERS");
        usersBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usersBtnActionPerformed(evt);
            }
        });
        productsBtn.setBackground(new java.awt.Color(255, 255, 255));
        productsBtn.setFont(new java.awt.Font("Tahoma", 1, 14));
        productsBtn.setText("PRODUCTS");
        productsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productsBtnActionPerformed(evt);
            }
        });
        Content.setBackground(new java.awt.Color(51, 153, 255));
        javax.swing.GroupLayout ContentLayout = new javax.swing.GroupLayout(Content);
        Content.setLayout(ContentLayout);
        ContentLayout.setHorizontalGroup(ContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGap(0, 0, Short.MAX_VALUE));
        ContentLayout.setVerticalGroup(ContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGap(0, 271, Short.MAX_VALUE));
        historyBtn.setBackground(new java.awt.Color(255, 255, 255));
        historyBtn.setFont(new java.awt.Font("Tahoma", 1, 14));
        historyBtn.setText("HISTORY");
        historyBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                historyBtnActionPerformed(evt);
            }
        });
        logsBtn.setBackground(new java.awt.Color(255, 255, 255));
        logsBtn.setFont(new java.awt.Font("Tahoma", 1, 14));
        logsBtn.setText("LOGS");
        logsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logsBtnActionPerformed(evt);
            }
        });
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(Content, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(usersBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(productsBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(historyBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(logsBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                .addContainerGap()));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(usersBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(productsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(historyBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(logsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Content, javax.swing.GroupLayout.DEFAULT_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addContainerGap()));
    }// </editor-fold>//GEN-END:initComponents

    private void usersBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (mgmtUser == null) return;
        mgmtUser.init();
        usersBtn.setForeground(Color.red);
        productsBtn.setForeground(Color.black);
        historyBtn.setForeground(Color.black);
        logsBtn.setForeground(Color.black);
        contentView.show(Content, "mgmtUser");
    }

    private void productsBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (mgmtProduct == null) return;
        mgmtProduct.init();
        usersBtn.setForeground(Color.black);
        productsBtn.setForeground(Color.red);
        historyBtn.setForeground(Color.black);
        logsBtn.setForeground(Color.black);
        contentView.show(Content, "mgmtProduct");
    }

    private void historyBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (mgmtHistory == null) return;
        mgmtHistory.init();
        usersBtn.setForeground(Color.black);
        productsBtn.setForeground(Color.black);
        historyBtn.setForeground(Color.red);
        logsBtn.setForeground(Color.black);
        contentView.show(Content, "mgmtHistory");
    }

    private void logsBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (mgmtLogs == null) return;
        mgmtLogs.init();
        usersBtn.setForeground(Color.black);
        productsBtn.setForeground(Color.black);
        historyBtn.setForeground(Color.black);
        logsBtn.setForeground(Color.red);
        contentView.show(Content, "mgmtLogs");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Content;
    private javax.swing.JButton historyBtn;
    private javax.swing.JButton logsBtn;
    private javax.swing.JButton productsBtn;
    private javax.swing.JButton usersBtn;
    // End of variables declaration//GEN-END:variables
}