package View;

import Controller.AuditLogger;
import Controller.AuthorizationService;
import Controller.SQLite;
import Model.History;
import Model.Product;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class MgmtHistory extends javax.swing.JPanel {
    public SQLite sqlite;
    public DefaultTableModel tableModel;
    private Frame frame;
    private String currentUsername = null;
    private AuditLogger logger;

    public void setUsername(String username) {
        this.currentUsername = username;
    }

    public MgmtHistory(SQLite sqlite) {
        initComponents();
        this.sqlite = sqlite;
        tableModel = (DefaultTableModel) table.getModel();
        table.getTableHeader().setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 14));
        javax.swing.table.DefaultTableCellRenderer rightAlign = new javax.swing.table.DefaultTableCellRenderer();
        rightAlign.setHorizontalAlignment(javax.swing.JLabel.RIGHT);
        table.getColumnModel().getColumn(2).setCellRenderer(rightAlign);
        table.getColumnModel().getColumn(3).setCellRenderer(rightAlign);
        table.getColumnModel().getColumn(4).setCellRenderer(rightAlign);
        table.getColumnModel().getColumn(5).setCellRenderer(rightAlign);
    }

    public void init() {
        // for (int i = tableModel.getRowCount(); i > 0; i--) tableModel.removeRow(0);
        // loadHistoryRows(sqlite.getHistory());

        if (frame != null && !AuthorizationService.isAuthorized(frame.main.currentUser, "VIEW_HISTORY")) {
            JOptionPane.showMessageDialog(this, "You are not authorized to view history.", 
                "Access Denied", JOptionPane.ERROR_MESSAGE);
            
            // Guard before using logger
            if (logger != null) {
                logger.log("AUTH_FAIL", "Unauthorized view history attempt");
            }

            // Redirect back to the proper home page based on role
            if (frame != null) {
                java.awt.EventQueue.invokeLater(() -> frame.mainNav());
            }

            return;
        }

        for (int i = tableModel.getRowCount(); i > 0; i--) tableModel.removeRow(0);
    
        if (currentUsername != null) {
            loadHistoryRows(sqlite.getHistoryByUser(currentUsername)); // filtered for client
        } else {
            loadHistoryRows(sqlite.getHistory()); // all for manager/admin
        }
    }

    private void loadHistoryRows(ArrayList<History> history) {
        for (History h : history) {
            try {
                // Product product = sqlite.getProduct(h.getName());
                // if (product == null) continue; // removed this so that history can still show even if product is deleted later
                tableModel.addRow(new Object[]{
                    h.getUsername(),
                    h.getName(),           // old product name from history
                    h.getStock(),
                    h.getPrice(),          // price at purchase time
                    h.getPrice() * h.getStock(),
                    h.getTimestamp()
                });
            } catch (Exception e) {
                // ERROR HANDLING: skip bad rows silently, never crash the table
            }
        }
    }

    public void designer(JTextField c, String text) {
        c.setFont(new java.awt.Font("Tahoma", 0, 18));
        c.setBackground(new java.awt.Color(240, 240, 240));
        c.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        c.setBorder(javax.swing.BorderFactory.createTitledBorder(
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
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        searchBtn = new javax.swing.JButton();
        reloadBtn = new javax.swing.JButton();
        table.setFont(new java.awt.Font("SansSerif", 0, 14));
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][]{{null,null,null,null,null,null},{null,null,null,null,null,null},{null,null,null,null,null,null},{null,null,null,null,null,null}},
            new String[]{"Username","Name","Stock","Price","Total","Timestamp"}
        ) {
            boolean[] canEdit = new boolean[]{false,false,false,false,false,false};
            public boolean isCellEditable(int r, int c) { return canEdit[c]; }
        });
        table.setRowHeight(24);
        table.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(table);
        if (table.getColumnModel().getColumnCount() > 0) {
            table.getColumnModel().getColumn(0).setPreferredWidth(160);
            table.getColumnModel().getColumn(1).setPreferredWidth(160);
            table.getColumnModel().getColumn(2).setMinWidth(80);
            table.getColumnModel().getColumn(3).setMinWidth(100);
            table.getColumnModel().getColumn(4).setMinWidth(100);
            table.getColumnModel().getColumn(5).setPreferredWidth(240);
        }
        searchBtn.setBackground(new java.awt.Color(255,255,255)); searchBtn.setFont(new java.awt.Font("Tahoma",1,14)); searchBtn.setText("SEARCH USERNAME OR PRODUCT");
        searchBtn.addActionListener(evt -> searchBtnActionPerformed(evt));
        reloadBtn.setBackground(new java.awt.Color(255,255,255)); reloadBtn.setFont(new java.awt.Font("Tahoma",1,14)); reloadBtn.setText("RELOAD");
        reloadBtn.addActionListener(evt -> reloadBtnActionPerformed(evt));
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(0,0,0)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(searchBtn,javax.swing.GroupLayout.DEFAULT_SIZE,javax.swing.GroupLayout.DEFAULT_SIZE,Short.MAX_VALUE).addGap(0,0,0)
                        .addComponent(reloadBtn,javax.swing.GroupLayout.DEFAULT_SIZE,javax.swing.GroupLayout.DEFAULT_SIZE,Short.MAX_VALUE))
                    .addComponent(jScrollPane1,javax.swing.GroupLayout.DEFAULT_SIZE,424,Short.MAX_VALUE))
                .addGap(0,0,0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(0,0,0)
                .addComponent(jScrollPane1,javax.swing.GroupLayout.DEFAULT_SIZE,222,Short.MAX_VALUE).addGap(0,0,0)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING,false)
                    .addComponent(searchBtn,javax.swing.GroupLayout.DEFAULT_SIZE,41,Short.MAX_VALUE)
                    .addComponent(reloadBtn,javax.swing.GroupLayout.DEFAULT_SIZE,javax.swing.GroupLayout.DEFAULT_SIZE,Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            JTextField searchFld = new JTextField();
            designer(searchFld, "SEARCH USERNAME OR PRODUCT");
            int result = JOptionPane.showConfirmDialog(null,
                new Object[]{searchFld}, "SEARCH HISTORY",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result != JOptionPane.OK_OPTION) return;

            String query = searchFld.getText().trim();

            // ── DATA VALIDATION ──────────────────────────────────
            if (query.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Search field cannot be empty.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (query.length() > 100) {
                JOptionPane.showMessageDialog(this, "Search query must not exceed 100 characters.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!query.matches("[a-zA-Z0-9 _\\-]+")) {
                JOptionPane.showMessageDialog(this, "Search query contains invalid characters.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Clear table and load filtered results via PreparedStatement LIKE query
            for (int i = tableModel.getRowCount(); i > 0; i--) tableModel.removeRow(0);
            // loadHistoryRows(sqlite.searchHistory(query));

            if (currentUsername != null) {
                // client — search only within their own history
                loadHistoryRows(sqlite.searchHistoryByUser(query, currentUsername));
            } else {
                // manager/admin — search all
                loadHistoryRows(sqlite.searchHistory(query));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void reloadBtnActionPerformed(java.awt.event.ActionEvent evt) {
        init();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton reloadBtn;
    private javax.swing.JButton searchBtn;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}