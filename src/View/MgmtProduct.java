package View;

import Controller.AuditLogger;
import Controller.AuthorizationService;
import Controller.SQLite;
import Model.Product;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class MgmtProduct extends javax.swing.JPanel {
    public SQLite sqlite;
    public Frame frame;
    public DefaultTableModel tableModel;
    private AuditLogger logger;

    public MgmtProduct(SQLite sqlite) {
        initComponents();
        this.sqlite = sqlite;
        tableModel = (DefaultTableModel) table.getModel();
        table.getTableHeader().setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 14));
    }

    public void init() {

        if (frame != null && !AuthorizationService.isAuthorized(frame.main.currentUser, "VIEW_PRODUCTS")) {
             JOptionPane.showMessageDialog(this, "You are not authorized to view products.", 
                "Access Denied", JOptionPane.ERROR_MESSAGE);

            // Guard before using logger
            if (logger != null) {
                logger.log("AUTH_FAIL", "Unauthorized view products attempt");
            }

            // Redirect back to the proper home page based on role
            if (frame != null) {
                java.awt.EventQueue.invokeLater(() -> frame.mainNav());
            }

            return;
        }

        for (int i = tableModel.getRowCount(); i > 0; i--)
            tableModel.removeRow(0);
        for (Product p : sqlite.getProduct()) {
            tableModel.addRow(new Object[] { p.getName(), p.getStock(), p.getPrice() });
        }
    }

    // Configure button visibility based on role (2.2.2)
    public void configureForRole(int role) {
        purchaseBtn.setVisible(role == 2); // Only Clients purchase
        addBtn.setVisible(role >= 3 && role <= 4);
        editBtn.setVisible(role >= 3 && role <= 4);
        deleteBtn.setVisible(role >= 3 && role <= 4);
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
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        purchaseBtn = new javax.swing.JButton();
        addBtn = new javax.swing.JButton();
        editBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        table.setFont(new java.awt.Font("SansSerif", 0, 14));
        table.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] { { null, null, null }, { null, null, null }, { null, null, null },
                        { null, null, null } },
                new String[] { "Name", "Stock", "Price" }) {
            boolean[] canEdit = new boolean[] { false, false, false };

            public boolean isCellEditable(int r, int c) {
                return canEdit[c];
            }
        });
        table.setRowHeight(24);
        table.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(table);
        if (table.getColumnModel().getColumnCount() > 0) {
            table.getColumnModel().getColumn(0).setMinWidth(50);
            table.getColumnModel().getColumn(1).setMaxWidth(100);
            table.getColumnModel().getColumn(2).setMaxWidth(100);
        }
        purchaseBtn.setBackground(new java.awt.Color(255, 255, 255));
        purchaseBtn.setFont(new java.awt.Font("Tahoma", 1, 14));
        purchaseBtn.setText("PURCHASE");
        purchaseBtn.addActionListener(evt -> purchaseBtnActionPerformed(evt));
        addBtn.setBackground(new java.awt.Color(255, 255, 255));
        addBtn.setFont(new java.awt.Font("Tahoma", 1, 14));
        addBtn.setText("ADD");
        addBtn.addActionListener(evt -> addBtnActionPerformed(evt));
        editBtn.setBackground(new java.awt.Color(255, 255, 255));
        editBtn.setFont(new java.awt.Font("Tahoma", 1, 14));
        editBtn.setText("EDIT");
        editBtn.addActionListener(evt -> editBtnActionPerformed(evt));
        deleteBtn.setBackground(new java.awt.Color(255, 255, 255));
        deleteBtn.setFont(new java.awt.Font("Tahoma", 1, 14));
        deleteBtn.setText("DELETE");
        deleteBtn.addActionListener(evt -> deleteBtnActionPerformed(evt));
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup().addGap(0, 0, 0)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(purchaseBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGap(0, 0, 0)
                                                .addComponent(addBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGap(0, 0, 0)
                                                .addComponent(editBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGap(0, 0, 0)
                                                .addComponent(deleteBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addComponent(jScrollPane1))
                                .addGap(0, 0, 0)));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup().addGap(0, 0, 0)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 222, Short.MAX_VALUE)
                                .addGap(0, 0, 0)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(deleteBtn, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(addBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(purchaseBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(editBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))));
    }// </editor-fold>//GEN-END:initComponents

    // ONLY CLIENTs
    private void purchaseBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (table.getSelectedRow() < 0)
            return;
        String productName = (String) tableModel.getValueAt(table.getSelectedRow(), 0);
        int availableStock = (int) tableModel.getValueAt(table.getSelectedRow(), 1);
        try {

            if (!AuthorizationService.isAuthorized(frame.main.currentUser, "PURCHASE")) {
                JOptionPane.showMessageDialog(this, "You are not authorized to purchase products.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                logger.log("AUTH_FAIL", "Unauthorized purchase attempt: " + productName);
                return;
            }

            JTextField stockFld = new JTextField("1");
            designer(stockFld, "QUANTITY");
            int result = JOptionPane.showConfirmDialog(null,
                    new Object[] { "How many " + productName + " do you want to purchase?", stockFld },
                    "PURCHASE PRODUCT", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result != JOptionPane.OK_OPTION)
                return;

            String qtyStr = stockFld.getText().trim();
            // Validate: numeric, positive, within range
            if (!qtyStr.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Quantity must be a positive whole number.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Non-numeric quantity on purchase: " + productName);
                return;
            }
            int qty = Integer.parseInt(qtyStr);
            if (qty <= 0 || qty > 99999) {
                JOptionPane.showMessageDialog(this, "Quantity must be between 1 and 99999.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Out-of-range quantity on purchase: " + productName);
                return;
            }
            if (qty > availableStock) {
                JOptionPane.showMessageDialog(this, "Insufficient stock. Available: " + availableStock,
                        "Purchase Failed", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = sqlite.purchaseProduct(logger.actor(), productName, qty, logger.now());
            if (success) {
                logger.log("PURCHASE", "Purchased " + qty + "x " + productName);
                JOptionPane.showMessageDialog(this, "Purchase successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                init();
            } else {
                JOptionPane.showMessageDialog(this, "Purchase failed. Please try again.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
            logger.log("SYSTEM_ERROR", "Error during purchase: " + productName);
        }
    }

    // STAFF or MANAGER
    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {
        try {

            if (!AuthorizationService.isAuthorized(frame.main.currentUser, "ADD_PRODUCT")) {
                JOptionPane.showMessageDialog(this, "You are not authorized to add products.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                logger.log("AUTH_FAIL", "Unauthorized product addition attempt");
                return;
            }

            JTextField nameFld = new JTextField();
            JTextField stockFld = new JTextField();
            JTextField priceFld = new JTextField();
            designer(nameFld, "PRODUCT NAME");
            designer(stockFld, "STOCK");
            designer(priceFld, "PRICE");
            int result = JOptionPane.showConfirmDialog(null,
                    new Object[] { "New Product Details:", nameFld, stockFld, priceFld },
                    "ADD PRODUCT", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result != JOptionPane.OK_OPTION)
                return;

            String name = nameFld.getText().trim();
            String stockStr = stockFld.getText().trim();
            String priceStr = priceFld.getText().trim();

            // Validate name
            if (name.isEmpty() || name.length() > 100) {
                JOptionPane.showMessageDialog(this, "Product name must be 1–100 characters.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Invalid product name on add");
                return;
            }
            if (!name.matches("[a-zA-Z0-9 _\\-]+")) {
                JOptionPane.showMessageDialog(this, "Product name contains invalid characters.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Illegal chars in product name: " + name);
                return;
            }
            // Validate stock
            if (!stockStr.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Stock must be a non-negative whole number.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Non-numeric stock on add product: " + name);
                return;
            }
            int stock = Integer.parseInt(stockStr);
            if (stock < 0 || stock > 99999) {
                JOptionPane.showMessageDialog(this, "Stock must be between 0 and 99999.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Out-of-range stock on add product: " + name);
                return;
            }
            // Validate price
            if (!priceStr.matches("\\d+(\\.\\d{1,2})?")) {
                JOptionPane.showMessageDialog(this, "Price must be a valid number (e.g. 99.99).", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Invalid price on add product: " + name);
                return;
            }
            double price = Double.parseDouble(priceStr);
            if (price < 0 || price > 9999999.99) {
                JOptionPane.showMessageDialog(this, "Price is out of acceptable range.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Out-of-range price on add product: " + name);
                return;
            }

            Product existing = sqlite.getProduct(name);
            if (existing != null) {
                JOptionPane.showMessageDialog(this, "A product with that name already exists.", 
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Duplicate product name attempted: " + name);
                return;
            }

            sqlite.addProduct(name, stock, price);
            logger.log("ADD_PRODUCT", "Product added: " + name + " (stock=" + stock + ", price=" + price + ")");
            JOptionPane.showMessageDialog(this, "Product added successfully.", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            init();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
            logger.log("SYSTEM_ERROR", "Error during add product");
        }
    }

    private void editBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (table.getSelectedRow() < 0)
            return;
        String oldName = (String) tableModel.getValueAt(table.getSelectedRow(), 0);
        try {

            if (!AuthorizationService.isAuthorized(frame.main.currentUser, "EDIT_PRODUCT")) {
                JOptionPane.showMessageDialog(this, "You are not authorized to edit products.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                logger.log("AUTH_FAIL", "Unauthorized product edit attempt");
                return;
            }

            JTextField nameFld = new JTextField(oldName);
            JTextField stockFld = new JTextField(tableModel.getValueAt(table.getSelectedRow(), 1) + "");
            JTextField priceFld = new JTextField(tableModel.getValueAt(table.getSelectedRow(), 2) + "");
            designer(nameFld, "PRODUCT NAME");
            designer(stockFld, "STOCK");
            designer(priceFld, "PRICE");
            int result = JOptionPane.showConfirmDialog(null,
                    new Object[] { "Edit Product Details:", nameFld, stockFld, priceFld },
                    "EDIT PRODUCT", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (result != JOptionPane.OK_OPTION)
                return;

            String newName = nameFld.getText().trim();
            String stockStr = stockFld.getText().trim();
            String priceStr = priceFld.getText().trim();

            if (newName.isEmpty() || newName.length() > 100) {
                JOptionPane.showMessageDialog(this, "Product name must be 1–100 characters.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Invalid name on edit product: " + oldName);
                return;
            }
            if (!newName.matches("[a-zA-Z0-9 _\\-]+")) {
                JOptionPane.showMessageDialog(this, "Product name contains invalid characters.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Illegal chars on edit product: " + oldName);
                return;
            }
            if (!stockStr.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Stock must be a non-negative whole number.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Non-numeric stock on edit product: " + oldName);
                return;
            }
            int stock = Integer.parseInt(stockStr);
            if (stock < 0 || stock > 99999) {
                JOptionPane.showMessageDialog(this, "Stock must be between 0 and 99999.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Out-of-range stock on edit product: " + oldName);
                return;
            }
            if (!priceStr.matches("\\d+(\\.\\d{1,2})?")) {
                JOptionPane.showMessageDialog(this, "Price must be a valid number (e.g. 99.99).", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Invalid price on edit product: " + oldName);
                return;
            }
            double price = Double.parseDouble(priceStr);
            if (price < 0 || price > 9999999.99) {
                JOptionPane.showMessageDialog(this, "Price is out of acceptable range.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                logger.log("VALIDATION_FAIL", "Out-of-range price on edit product: " + oldName);
                return;
            }

            if (!newName.equals(oldName)) {
                Product existing = sqlite.getProduct(newName);
                if (existing != null) {
                    JOptionPane.showMessageDialog(this, "A product with that name already exists.", 
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                    logger.log("VALIDATION_FAIL", "Duplicate product name on edit: " + oldName + " → " + newName);
                    return;
                }
            }

            sqlite.updateProduct(oldName, newName, stock, price);
            logger.log("EDIT_PRODUCT", "Product updated: " + oldName + " → " + newName);
            JOptionPane.showMessageDialog(this, "Product updated successfully.", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            init();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
            logger.log("SYSTEM_ERROR", "Error during edit product: " + oldName);
        }
    }

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (table.getSelectedRow() < 0)
            return;
        String name = (String) tableModel.getValueAt(table.getSelectedRow(), 0);
        try {

            if (!AuthorizationService.isAuthorized(frame.main.currentUser, "DELETE_PRODUCT")) {
                JOptionPane.showMessageDialog(this, "You are not authorized to delete products.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                logger.log("AUTH_FAIL", "Unauthorized product deletion attempt");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(null,
                    "Are you sure you want to delete " + name + "?",
                    "DELETE PRODUCT", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION)
                return;

            sqlite.removeProduct(name);
            logger.log("DELETE_PRODUCT", "Product deleted: " + name);
            init();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
            logger.log("SYSTEM_ERROR", "Error during delete product: " + name);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JButton editBtn;
    private javax.swing.JScrollPane jScrollPane1;
    javax.swing.JButton purchaseBtn; // package-private so AdminHome can access if needed
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}