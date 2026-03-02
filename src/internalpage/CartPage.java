package internalpage;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Image;
import java.util.List;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class CartPage extends javax.swing.JFrame {

    // Kani nga list mao ang sudlanan sa atong items para mapasa sa payment
    java.util.List<CartItem> localCartList;
    double grandTotal = 0;
    private JButton btnPlaceOrder; 

    public CartPage() {
        initComponents();
        initManualButton(); 
    }

    private void initManualButton() {
        btnPlaceOrder = new JButton("PLACE ORDER");
        btnPlaceOrder.setBackground(new java.awt.Color(0, 153, 51)); // Green
        btnPlaceOrder.setForeground(java.awt.Color.WHITE);
        btnPlaceOrder.setFont(new java.awt.Font("Tahoma", 1, 14));
        btnPlaceOrder.setAlignmentX(CENTER_ALIGNMENT); 
        btnPlaceOrder.setMaximumSize(new Dimension(300, 50));

        // LOGIC: Inig click, moadto sa payment window
        btnPlaceOrder.addActionListener(e -> {
            if (grandTotal <= 0 || localCartList == null || localCartList.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Empty pa imong cart!");
            } else {
                // SAKTONG PAG-TAWAG SA PAYMENT FRAME:
                payment p = new payment();
                p.setData(localCartList, grandTotal); // I-pasa ang listahan ug total
                p.setVisible(true);
                this.dispose(); // I-close ang CartPage
            }
        });
    }

    public void loadCart(List<CartItem> items) {
        // I-save nato ang nadawat nga items sa atong local variable
        this.localCartList = items; 
        
        cartMainPanel.removeAll();
        grandTotal = 0;

        for (CartItem item : items) {
            JPanel row = new JPanel(new BorderLayout(15, 0));
            row.setBackground(java.awt.Color.WHITE);
            row.setBorder(new EmptyBorder(10, 10, 10, 10));
            row.setMaximumSize(new Dimension(800, 100));

            JLabel picLabel = new JLabel();
            picLabel.setPreferredSize(new Dimension(80, 80));
            try {
                ImageIcon icon = null;
                if (item.imgPath != null && item.imgPath.startsWith("/images")) {
                    java.net.URL imgURL = getClass().getResource(item.imgPath);
                    if (imgURL != null) icon = new ImageIcon(imgURL);
                } else if (item.imgPath != null) {
                    java.io.File file = new java.io.File(item.imgPath);
                    if (file.exists()) icon = new ImageIcon(item.imgPath);
                }

                if (icon != null) {
                    Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                    picLabel.setIcon(new ImageIcon(img));
                } else {
                    picLabel.setText("No Image");
                }
            } catch (Exception e) {
                picLabel.setText("Error");
            }

            JLabel details = new JLabel("<html><font size='5'><b>" + item.name + "</b></font><br>"
                    + "<font size='4' color='gray'>Qty: " + item.qty + " @ ₱" + item.price + "</font></html>");

            double subtotal = item.price * item.qty;
            grandTotal += subtotal;

            JLabel price = new JLabel("₱" + String.format("%.2f", subtotal));
            price.setFont(new java.awt.Font("Tahoma", 1, 16));
            price.setForeground(new java.awt.Color(204, 0, 102));

            row.add(picLabel, BorderLayout.WEST);
            row.add(details, BorderLayout.CENTER);
            row.add(price, BorderLayout.EAST);

            cartMainPanel.add(row);
            cartMainPanel.add(Box.createVerticalStrut(10));
        }

        // Display sa Grand Total Label
        if (lblTotal != null) {
            lblTotal.setText("GRAND TOTAL: ₱" + String.format("%.2f", grandTotal));
            lblTotal.setAlignmentX(CENTER_ALIGNMENT);
            cartMainPanel.add(lblTotal);
        }

        cartMainPanel.add(Box.createVerticalStrut(20));
        cartMainPanel.add(btnPlaceOrder);

        cartMainPanel.revalidate();
        cartMainPanel.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        cartMainPanel = new javax.swing.JPanel();
        lblTotal = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cartMainPanel.setLayout(new javax.swing.BoxLayout(cartMainPanel, javax.swing.BoxLayout.Y_AXIS));
        cartMainPanel.add(lblTotal);

        jScrollPane2.setViewportView(cartMainPanel);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 725, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 553, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel cartMainPanel;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblTotal;
    // End of variables declaration//GEN-END:variables
}
