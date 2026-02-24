
package Adoption;

import config.DBConnection;
import static config.usersession.Firstname;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import jdk.nashorn.internal.runtime.regexp.joni.Config;


public class transaction extends javax.swing.JFrame {
Connection con;
  
    public transaction() {
        initComponents();
      if (!DBConnection.usersession.isLoggedIn) {
          JOptionPane.showMessageDialog(null, "You must log in first!");
          login li = new login();
          li.setVisible(true);
          
          this.dispose();
           return;
      }
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        adf = new javax.swing.JLabel();
        adl = new javax.swing.JLabel();
        ads = new javax.swing.JLabel();
        dgn = new javax.swing.JLabel();
        dgg = new javax.swing.JLabel();
        usn = new javax.swing.JLabel();
        txtDoggender = new javax.swing.JTextField();
        txtFirstname = new javax.swing.JTextField();
        txtLastname = new javax.swing.JTextField();
        txtUsername = new javax.swing.JTextField();
        txtAddress = new javax.swing.JTextField();
        txtDogname = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        dgb = new javax.swing.JLabel();
        txtDogbreed = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Cambria", 1, 18)); // NOI18N
        jLabel1.setText("FILL UP THIS FORM");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 220, 50));

        adf.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        adf.setText("Adopter Firstname:");
        jPanel1.add(adf, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 130, -1, -1));

        adl.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        adl.setText("Adopter Lastname:");
        jPanel1.add(adl, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 170, -1, -1));

        ads.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        ads.setText("Address:");
        jPanel1.add(ads, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 250, -1, -1));

        dgn.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        dgn.setText("Dog Adopted:");
        jPanel1.add(dgn, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 290, -1, -1));

        dgg.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        dgg.setText("Dog Gender:");
        jPanel1.add(dgg, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 370, -1, -1));

        usn.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        usn.setText("Username:");
        jPanel1.add(usn, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 210, -1, -1));
        jPanel1.add(txtDoggender, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 360, 240, 30));
        jPanel1.add(txtFirstname, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 120, 240, 30));
        jPanel1.add(txtLastname, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 160, 240, 30));
        jPanel1.add(txtUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 200, 240, 30));
        jPanel1.add(txtAddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 240, 240, 30));

        txtDogname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDognameActionPerformed(evt);
            }
        });
        jPanel1.add(txtDogname, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 280, 240, 30));

        jButton1.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        jButton1.setText("DONE");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 580, 180, 60));

        dgb.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        dgb.setText("Dog Breed:");
        jPanel1.add(dgb, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 330, -1, -1));
        jPanel1.add(txtDogbreed, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 320, 240, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1013, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 652, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtDognameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDognameActionPerformed
        
    }//GEN-LAST:event_txtDognameActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         
        
        try {
    if (txtFirstname.getText().trim().isEmpty() ||
        txtLastname.getText().trim().isEmpty() ||
        txtUsername.getText().trim().isEmpty() ||
        txtAddress.getText().trim().isEmpty() ||
        txtDogname.getText().trim().isEmpty() ||
        txtDogbreed.getText().trim().isEmpty() ||
        txtDoggender.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(null, "Please fill in all fields!");
        return;
    }

    Connection con = DBConnection.connectDB();

    String sql = "INSERT INTO `transaction` "
            + "(Firstname, Lastname, Username, Address, Dogname, Dogbreed, Doggender) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    PreparedStatement pst = con.prepareStatement(sql);

    pst.setString(1, txtFirstname.getText().trim());
    pst.setString(2, txtLastname.getText().trim());
    pst.setString(3, txtUsername.getText().trim());
    pst.setString(4, txtAddress.getText().trim());
    pst.setString(5, txtDogname.getText().trim());
    pst.setString(6, txtDogbreed.getText().trim());
    pst.setString(7, txtDoggender.getText().trim());

    pst.executeUpdate();

    JOptionPane.showMessageDialog(null, "Adoption Transaction Saved Successfully!");

  
    txtFirstname.setText("");
    txtLastname.setText("");
    txtUsername.setText("");
    txtAddress.setText("");
    txtDogname.setText("");
    txtDogbreed.setText("");
    txtDoggender.setText("");

    pst.close();
    con.close();

} catch (Exception e) {
    JOptionPane.showMessageDialog(null, e);
}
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
            java.util.logging.Logger.getLogger(transaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(transaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(transaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(transaction.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new transaction().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel adf;
    private javax.swing.JLabel adl;
    private javax.swing.JLabel ads;
    private javax.swing.JLabel dgb;
    private javax.swing.JLabel dgg;
    private javax.swing.JLabel dgn;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtDogbreed;
    private javax.swing.JTextField txtDoggender;
    private javax.swing.JTextField txtDogname;
    private javax.swing.JTextField txtFirstname;
    private javax.swing.JTextField txtLastname;
    private javax.swing.JTextField txtUsername;
    private javax.swing.JLabel usn;
    // End of variables declaration//GEN-END:variables

    
}
