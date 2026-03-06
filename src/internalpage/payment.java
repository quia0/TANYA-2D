/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package internalpage;

import javax.swing.JOptionPane;

/**
 *
 * @author aldre
 */
public class payment extends javax.swing.JFrame {

    java.util.List<CartItem> localCartList;

    /**
     * Creates new form payment
     */
    public payment() {
        initComponents();

    }

    public void setTotal(double amount) {
        lblDisplayTotal.setText("₱" + String.format("%.2f", amount));
    }

    public void setData(java.util.List<CartItem> items, double total) {
        this.localCartList = items;
        lblDisplayTotal.setText("₱" + String.format("%.2f", total));
        printReciept(items, total, "---", "---");
    }

    public void printReciept(java.util.List<CartItem> items, double grandTotal, String cash, String changeVal) {
        StringBuilder sb = new StringBuilder();
        String date = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date());

        // Header
        sb.append("==========================================\n");
        sb.append("            TINDAHAN SA BUWAK PATAY       \n");
        sb.append("            CONTACT:09603847272           \n");
        sb.append("==========================================\n");
        sb.append(" Date: ").append(date).append("\n");
        sb.append("------------------------------------------\n");
        sb.append(String.format("%-18s %5s %12s\n", "ITEM", "QTY", "PRICE"));
        sb.append("------------------------------------------\n");

        // Loop sa tanang items sa Cart
        for (CartItem item : items) {
            double itemTotal = item.price * item.qty;
            sb.append(String.format("%-18s %5d %12.2f\n",
                    item.name.length() > 18 ? item.name.substring(0, 15) + "..." : item.name,
                    item.qty,
                    itemTotal));
        }

        // Footer / Totals
        sb.append("------------------------------------------\n");
        sb.append(String.format("%-24s %12.2f\n", "GRAND TOTAL:", grandTotal));
        sb.append(String.format("%-24s %12s\n", "CASH:", "₱" + cash));
        sb.append(String.format("%-24s %12s\n", "CHANGE:", changeVal));
        sb.append("==========================================\n");
        sb.append("   Salamat sa Pagpalit, balik nyamo!   \n");
        sb.append("==========================================\n");

        jTextArea2.setText(sb.toString());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCash = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        btnpay = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        lblDisplayTotal = new javax.swing.JLabel();
        change = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "RESIBO", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Times New Roman", 1, 24))); // NOI18N

        jTextArea2.setEditable(false);
        jTextArea2.setColumns(20);
        jTextArea2.setFont(new java.awt.Font("Monospaced", 1, 14)); // NOI18N
        jTextArea2.setRows(5);
        jScrollPane5.setViewportView(jTextArea2);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 354, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 434, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(255, 153, 255));
        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 153, 255));
        jLabel1.setText(" PAYMENT");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 347, 77));
        jPanel2.add(txtCash, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 168, 64));

        jButton1.setText("CLEAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(196, 231, -1, -1));

        btnpay.setText("PAY");
        btnpay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnpayActionPerformed(evt);
            }
        });
        jPanel2.add(btnpay, new org.netbeans.lib.awtextra.AbsoluteConstraints(57, 392, 234, 69));

        jLabel2.setText("TOTAL");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 128, 75, 30));

        lblDisplayTotal.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jPanel2.add(lblDisplayTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 120, 130, 42));
        jPanel2.add(change, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 285, 168, 56));

        jLabel4.setText("CHANGE");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 308, -1, -1));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(39, 39, 39))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnpayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnpayActionPerformed
        try {
        String totalText = lblDisplayTotal.getText().replace("₱", "").replace(",", "");
        double totalAmount = Double.parseDouble(totalText);

        if (txtCash.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Palihog butangi og Cash!");
            return;
        }

        double cashAmount = Double.parseDouble(txtCash.getText().trim());

        if (cashAmount < totalAmount) {
            JOptionPane.showMessageDialog(this, "Kulang imong kwarta, mego!");
        } else {
            double result = cashAmount - totalAmount;
            String changeText = "₱" + String.format("%.2f", result);
            change.setText(changeText);
            
            // I-build ang receipt text
            StringBuilder sb = new StringBuilder();
            String date = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date());
            sb.append("==========================================\n");
            sb.append("        TINDAHAN SA BUWAK PATAY          \n");
            sb.append("          CONTACT: 09603847272           \n");
            sb.append("==========================================\n");
            sb.append(" Date: ").append(date).append("\n");
            sb.append("------------------------------------------\n");
            sb.append(String.format("%-18s %5s %12s\n", "ITEM", "QTY", "PRICE"));
            sb.append("------------------------------------------\n");
            if (localCartList != null) {
                for (CartItem item : localCartList) {
                    double itemTotal = item.price * item.qty;
                    sb.append(String.format("%-18s %5d %12.2f\n",
                        item.name.length() > 18 ? item.name.substring(0, 15) + "..." : item.name,
                        item.qty, itemTotal));
                }
            }
            sb.append("------------------------------------------\n");
            sb.append(String.format("%-24s %12.2f\n", "GRAND TOTAL:", totalAmount));
            sb.append(String.format("%-24s %12s\n", "CASH:", "₱" + txtCash.getText().trim()));
            sb.append(String.format("%-24s %12s\n", "CHANGE:", changeText));
            sb.append("==========================================\n");
            sb.append("        ✔ PAYMENT SUCCESSFUL!           \n");
            sb.append("   Salamat sa Pagpalit, balik nyamo!    \n");
            sb.append("==========================================\n");

            // Buksan ang reciepts frame
            reciepts receiptFrame = new reciepts();
            receiptFrame.setReceiptData(sb.toString());
            receiptFrame.setVisible(true);
            this.dispose(); // Isara ang payment window
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid input! Numero lang ang ibutang sa Cash.");
    }
    }//GEN-LAST:event_btnpayActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        txtCash.setText(" ");
    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(payment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(payment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(payment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(payment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new payment().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnpay;
    private javax.swing.JLabel change;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTextArea jTextArea2;
    private javax.swing.JLabel lblDisplayTotal;
    private javax.swing.JTextField txtCash;
    // End of variables declaration//GEN-END:variables
}
