package internalpage;

import config.config;
import java.util.List;
import javax.swing.JOptionPane;
import user.userdashboard;

public class flowers extends javax.swing.JFrame {

    java.util.List<CartItem> myCartList = new java.util.ArrayList<>();
    config conf = new config();
    double grandTotal = 0;

    public flowers() {
        initComponents();
        displayFlowers();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 153, 255));
        jPanel1.setForeground(new java.awt.Color(255, 51, 51));
        jPanel1.setMaximumSize(new java.awt.Dimension(1000, 700));
        jPanel1.setPreferredSize(new java.awt.Dimension(1000, 700));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton2.setText("VIEW CART");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 610, 150, 40));

        jButton1.setText("REFRESH");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 40, 130, -1));

        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(700, 2000));
        jPanel2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 20, 20));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel3.setPreferredSize(new java.awt.Dimension(200, 260));
        jPanel3.setLayout(new java.awt.BorderLayout());
        jPanel2.add(jPanel3);

        jScrollPane1.setViewportView(jPanel2);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 500, 530));

        jButton3.setText("Return...");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 640, 120, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 534, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 667, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

        CartPage cp = new CartPage();
        cp.loadCart(myCartList);
        cp.setVisible(true);
        
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        displayFlowers();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        userdashboard home = new userdashboard();
        home.setVisible(true);
        this.dispose(); // Isara ang receipt window
    }//GEN-LAST:event_jButton3ActionPerformed
    public void displayFlowers() {
        try {
            java.sql.ResultSet rs = conf.getData("SELECT * FROM tbl_products");
            jPanel2.removeAll();

            while (rs.next()) {
                String pName = rs.getString("p_name");
                double pPrice = rs.getDouble("p_price");
                String imgPath = rs.getString("p_image");

                // ================= PRODUCT CARD =================
                javax.swing.JPanel card = new javax.swing.JPanel();
                card.setPreferredSize(new java.awt.Dimension(220, 320));
                card.setBackground(java.awt.Color.WHITE);
                card.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 192, 203), 2));
                card.setLayout(new java.awt.BorderLayout(5, 5));

                // ================= IMAGE =================
                javax.swing.JLabel imgLabel = new javax.swing.JLabel();
                imgLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

                try {
                    javax.swing.ImageIcon icon;

                    if (imgPath.startsWith("/images")) {

                        java.net.URL imgURL = getClass().getResource(imgPath);
                        icon = (imgURL != null) ? new javax.swing.ImageIcon(imgURL) : null;
                    } else {

                        java.io.File file = new java.io.File(imgPath);
                        icon = (file.exists()) ? new javax.swing.ImageIcon(imgPath) : null;
                    }

                    if (icon != null) {
                        java.awt.Image img = icon.getImage().getScaledInstance(140, 140, java.awt.Image.SCALE_SMOOTH);
                        imgLabel.setIcon(new javax.swing.ImageIcon(img));
                    } else {
                        imgLabel.setText("No Image");
                    }
                } catch (Exception e) {
                    imgLabel.setText("Error");
                    System.out.println("Image Load Error: " + e.getMessage());
                }
                card.add(imgLabel, java.awt.BorderLayout.CENTER);

                // ================= BOTTOM PANEL =================
                javax.swing.JPanel bottomPanel = new javax.swing.JPanel(new java.awt.GridLayout(3, 1));
                bottomPanel.setBackground(java.awt.Color.WHITE);

                javax.swing.JLabel namePriceLbl = new javax.swing.JLabel("<html><center><b>" + pName
                        + "</b><br><font color='red'>₱" + String.format("%.2f", pPrice) + "</font></center></html>");
                namePriceLbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

                javax.swing.JSpinner qtySpinner = new javax.swing.JSpinner(new javax.swing.SpinnerNumberModel(0, 0, 100, 1));

                javax.swing.JButton addBtn = new javax.swing.JButton("Add to Cart");
                addBtn.setBackground(new java.awt.Color(255, 105, 180));
                addBtn.setForeground(java.awt.Color.WHITE);

                // ================= ADD TO CART ACTION =================
                addBtn.addActionListener(e -> {
                    int qty = (int) qtySpinner.getValue();
                    myCartList.add(new CartItem(pName, pPrice, qty, imgPath));
                    JOptionPane.showMessageDialog(this, qty + " " + pName + " added to cart!");
                    qtySpinner.setValue(1);
                });

                bottomPanel.add(namePriceLbl);
                bottomPanel.add(qtySpinner);
                bottomPanel.add(addBtn);

                card.add(bottomPanel, java.awt.BorderLayout.SOUTH);
                jPanel2.add(card);
            }
            jPanel2.revalidate();
            jPanel2.repaint();
        } catch (java.sql.SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
