package internalpage;

import config.config;
import javax.swing.JOptionPane;
import mainpage.login;

public class ShopPage extends javax.swing.JFrame {

    String destination = "";
    config conf = new config();

    public ShopPage() {
        initComponents();
        displayProducts();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainpanel = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        txtName3 = new javax.swing.JTextField();
        txtPrice3 = new javax.swing.JTextField();
        lbl_path3 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProducts = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        home = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(214748, 2147483647));
        setPreferredSize(new java.awt.Dimension(1000, 644));
        getContentPane().setLayout(null);

        mainpanel.setBackground(new java.awt.Color(255, 153, 204));
        mainpanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jButton1.setText("LOG OUT");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        mainpanel.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 560, 110, -1));

        jPanel1.setBackground(new java.awt.Color(255, 204, 204));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        mainpanel.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 590));

        jPanel5.setBackground(new java.awt.Color(255, 91, 248));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "ADDING NEW PRODUCT", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 18), new java.awt.Color(0, 225, 200))); // NOI18N
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setText("Product Name:");
        jPanel5.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, 80, 32));

        jLabel15.setText("Image");
        jPanel5.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 190, -1, -1));

        jLabel17.setText("Price:");
        jPanel5.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 140, -1, -1));
        jPanel5.add(txtName3, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 80, 220, 30));

        txtPrice3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPrice3ActionPerformed(evt);
            }
        });
        jPanel5.add(txtPrice3, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 130, 220, 30));

        lbl_path3.setText("Choose File");
        lbl_path3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lbl_path3ActionPerformed(evt);
            }
        });
        jPanel5.add(lbl_path3, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 180, 110, 30));

        jButton6.setText("ADD PRODUCT");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 250, 190, 40));

        mainpanel.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 460, 450));

        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        mainpanel.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 90, 90, 20));

        jButton4.setText("Delete");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        mainpanel.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 90, 90, 20));

        jButton5.setText("Add");
        mainpanel.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 90, 90, 20));

        tblProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "NAME", "PRICE"
            }
        ));
        tblProducts.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblProductsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblProducts);

        mainpanel.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 120, 570, 430));

        jPanel2.setBackground(new java.awt.Color(255, 204, 204));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        home.setBackground(new java.awt.Color(153, 0, 0));
        home.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        home.setText("HOME");
        home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeActionPerformed(evt);
            }
        });
        jPanel2.add(home, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 110, 20));

        jButton3.setBackground(new java.awt.Color(153, 0, 0));
        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jButton3.setText("PRODUCT");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 10, 150, 20));

        mainpanel.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 1210, 60));

        getContentPane().add(mainpanel);
        mainpanel.setBounds(0, 0, 1170, 600);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void homeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeActionPerformed
        admindash lg = new admindash();
        lg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_homeActionPerformed

    private void tblProductsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblProductsMouseClicked
        int row = tblProducts.getSelectedRow();

        if (row != -1) {
            try {

                Object nameObj = tblProducts.getValueAt(row, 1);
                txtName3.setText(nameObj != null ? nameObj.toString() : "");

                Object priceObj = tblProducts.getValueAt(row, 2);
                txtPrice3.setText(priceObj != null ? priceObj.toString() : "");

            } catch (Exception e) {
                System.out.println("Error loading row data: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_tblProductsMouseClicked

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        int row = tblProducts.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Palihog pili og produkto nga gusto nimo i-delete!");
        } else {
            int confirm = JOptionPane.showConfirmDialog(this, "Sigurado ka nga gusto nimo i-delete kini?", "Warning", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                String id = tblProducts.getValueAt(row, 0).toString();

                // SQL Query para sa delete
                String sql = "DELETE FROM tbl_products WHERE p_id = ?";

                conf.deleteRecord(sql, id);

                JOptionPane.showMessageDialog(this, "Product Deleted!");
                displayProducts();

                txtName3.setText("");
                txtPrice3.setText("");
            }
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        int row = tblProducts.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Palihog pili og produkto sa table!");
        } else {
            try {
                String id = tblProducts.getValueAt(row, 0).toString();
                String name = txtName3.getText();
                double price = Double.parseDouble(txtPrice3.getText());

                String sql = "UPDATE tbl_products SET p_name = ?, p_price = ? WHERE p_id = ?";

                conf.updateRecord(sql, name, price, id);

                JOptionPane.showMessageDialog(this, "Product Updated Successfully!");
                displayProducts();

                // Clear fields
                txtName3.setText("");
                txtPrice3.setText("");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid Price!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        String pName = txtName3.getText().trim();
    String pPriceStr = txtPrice3.getText().trim();

    // ✅ CHECK: Kung empty ang fields
    if (pName.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Palihog butangi og Product Name!", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    if (pPriceStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Palihog butangi og Price!", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // ✅ CHECK: Kung walang piniling image
    if (destination == null || destination.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Palihog mag-choose og Image!", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // ✅ CHECK: Kung negatibo o zero ang price
    try {
        double pPrice = Double.parseDouble(pPriceStr);

        if (pPrice <= 0) {
            JOptionPane.showMessageDialog(this, "Ang Price kinahanglan mas dako sa zero!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String sql = "INSERT INTO tbl_products (p_name, p_price, p_image) VALUES (?, ?, ?)";
        conf.addRecord(sql, pName, pPrice, destination);

        JOptionPane.showMessageDialog(this, "Product Added Successfully!");

        // ✅ Clear fields ug reset image
        txtName3.setText("");
        txtPrice3.setText("");
        lbl_path3.setText("Choose File");
        destination = "";

        displayProducts();

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Numero lang ang ibutang sa Price!", "Error", JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void lbl_path3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lbl_path3ActionPerformed
        javax.swing.JFileChooser fileChooser = new javax.swing.JFileChooser();

        javax.swing.filechooser.FileNameExtensionFilter filter
        = new javax.swing.filechooser.FileNameExtensionFilter("Images", "jpg", "png", "jpeg");
        fileChooser.setFileFilter(filter);

        int result = fileChooser.showOpenDialog(null);

        if (result == javax.swing.JFileChooser.APPROVE_OPTION) {
            java.io.File selectedFile = fileChooser.getSelectedFile();
            destination = selectedFile.getAbsolutePath();

            lbl_path3.setText(selectedFile.getName());
        }
    }//GEN-LAST:event_lbl_path3ActionPerformed

    private void txtPrice3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrice3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrice3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        this.dispose();
        login ad = new login();
        ad.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    public void displayProducts() {
        try {
            java.sql.ResultSet rs = conf.getData("SELECT p_id, p_name, p_price FROM tbl_products");
            javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblProducts.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("p_id"),
                    rs.getString("p_name"),
                    rs.getString("p_price")
                });
            }
        } catch (java.sql.SQLException e) {
            System.out.println("Error displaying products: " + e.getMessage());
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ShopPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ShopPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ShopPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ShopPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ShopPage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton home;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton lbl_path3;
    private javax.swing.JPanel mainpanel;
    private javax.swing.JTable tblProducts;
    private javax.swing.JTextField txtName3;
    private javax.swing.JTextField txtPrice3;
    // End of variables declaration//GEN-END:variables
}
