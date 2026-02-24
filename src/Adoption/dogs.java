
package Adoption;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;


public class dogs extends javax.swing.JFrame {

  
    public dogs() {
        initComponents();
        displayUser();
    }
    
        void displayUser(){
         DBConnection con = new DBConnection();
         String sql = "SELECT * FROM table_dogs";
         con.displayData(sql, usertable1);
        
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel8 = new javax.swing.JPanel();
        customer = new javax.swing.JButton();
        dashboard = new javax.swing.JButton();
        reports1 = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        customer1 = new javax.swing.JButton();
        dashboard1 = new javax.swing.JButton();
        reports2 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        usertable1 = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        search = new javax.swing.JButton();
        searchText = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel8.setBackground(new java.awt.Color(153, 153, 153));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        customer.setBackground(new java.awt.Color(153, 204, 255));
        customer.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        customer.setText("Dogs");
        customer.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        customer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                customerMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                customerMouseEntered(evt);
            }
        });
        customer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customerActionPerformed(evt);
            }
        });
        jPanel8.add(customer, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 160, 139, 33));

        dashboard.setBackground(new java.awt.Color(153, 204, 255));
        dashboard.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        dashboard.setText("Dashboard");
        dashboard.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        dashboard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dashboardMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dashboardMouseEntered(evt);
            }
        });
        dashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dashboardActionPerformed(evt);
            }
        });
        jPanel8.add(dashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 100, 139, 33));

        reports1.setBackground(new java.awt.Color(153, 204, 255));
        reports1.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        reports1.setText("PENDINGS");
        reports1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        reports1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reports1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                reports1MouseEntered(evt);
            }
        });
        reports1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reports1ActionPerformed(evt);
            }
        });
        jPanel8.add(reports1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 220, 139, 33));

        getContentPane().add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 274, 590));

        jPanel9.setBackground(new java.awt.Color(153, 153, 153));
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        customer1.setBackground(new java.awt.Color(153, 204, 255));
        customer1.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        customer1.setText("Dogs");
        customer1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        customer1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                customer1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                customer1MouseEntered(evt);
            }
        });
        customer1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customer1ActionPerformed(evt);
            }
        });
        jPanel9.add(customer1, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 160, 139, 33));

        dashboard1.setBackground(new java.awt.Color(153, 204, 255));
        dashboard1.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        dashboard1.setText("Dashboard");
        dashboard1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        dashboard1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dashboard1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dashboard1MouseEntered(evt);
            }
        });
        dashboard1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dashboard1ActionPerformed(evt);
            }
        });
        jPanel9.add(dashboard1, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 100, 139, 33));

        reports2.setBackground(new java.awt.Color(153, 204, 255));
        reports2.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        reports2.setText("PENDINGS");
        reports2.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        reports2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reports2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                reports2MouseEntered(evt);
            }
        });
        reports2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reports2ActionPerformed(evt);
            }
        });
        jPanel9.add(reports2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 220, 139, 33));

        getContentPane().add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 274, 590));

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setBackground(new java.awt.Color(0, 0, 0));
        jLabel2.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        jLabel2.setText("DOGS PAGE");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, -1));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 740, 50));

        usertable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(usertable1);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 710, 410));

        jButton2.setText("ADD");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 80, 30));

        jButton4.setText("REFRESH");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 120, -1, 30));

        search.setText("SEARCH");
        search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });
        jPanel2.add(search, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 120, 80, 30));

        searchText.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchTextActionPerformed(evt);
            }
        });
        searchText.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                searchTextKeyTyped(evt);
            }
        });
        jPanel2.add(searchText, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 120, 250, 30));

        jButton5.setText("DELETE");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 120, 80, 30));

        jButton6.setText("EDIT");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 120, 80, 30));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 0, 750, 590));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void customerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customerMouseClicked

    }//GEN-LAST:event_customerMouseClicked

    private void customerMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customerMouseEntered

    }//GEN-LAST:event_customerMouseEntered

    private void customerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customerActionPerformed

    }//GEN-LAST:event_customerActionPerformed

    private void dashboardMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseClicked

    }//GEN-LAST:event_dashboardMouseClicked

    private void dashboardMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseEntered

    }//GEN-LAST:event_dashboardMouseEntered

    private void dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboardActionPerformed
        admindashh ad = new admindashh();
        ad.setVisible(true);
        this.dispose(); // TODO add your handling code
    }//GEN-LAST:event_dashboardActionPerformed

    private void reports1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reports1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_reports1MouseClicked

    private void reports1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reports1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_reports1MouseEntered

    private void reports1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reports1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_reports1ActionPerformed

    private void customer1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customer1MouseClicked

    }//GEN-LAST:event_customer1MouseClicked

    private void customer1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_customer1MouseEntered

    }//GEN-LAST:event_customer1MouseEntered

    private void customer1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customer1ActionPerformed

    }//GEN-LAST:event_customer1ActionPerformed

    private void dashboard1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboard1MouseClicked

    }//GEN-LAST:event_dashboard1MouseClicked

    private void dashboard1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboard1MouseEntered

    }//GEN-LAST:event_dashboard1MouseEntered

    private void dashboard1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboard1ActionPerformed
        admindashh ad = new admindashh();
        ad.setVisible(true);
        this.dispose(); // TODO add your handling code
    }//GEN-LAST:event_dashboard1ActionPerformed

    private void reports2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reports2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_reports2MouseClicked

    private void reports2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reports2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_reports2MouseEntered

    private void reports2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reports2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_reports2ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
      new adddog().setVisible(true);
      
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        dogs ds = new dogs();
        ds.setVisible(true);
        this.dispose(); // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchActionPerformed

    private void searchTextKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchTextKeyTyped
        String searchValue = searchText.getText().trim();

        if (searchValue.isEmpty()) {
            displayUser();
            return;
        }

        // Assuming table_dogs columns: Id, Name, Breed, Gender, Status
        String sql = "SELECT * FROM table_dogs WHERE " +
                     "CAST(Id AS TEXT) LIKE ? OR " +
                     "Name LIKE ? OR " +
                     "Breed LIKE ? OR " +
                     "Gender LIKE ? OR " +
                     "Status LIKE ?";

        DBConnection db = new DBConnection();
        db.displayData(sql, usertable1,
                "%" + searchValue + "%",
                "%" + searchValue + "%",
                "%" + searchValue + "%",
                "%" + searchValue + "%",
                "%" + searchValue + "%");
    }//GEN-LAST:event_searchTextKeyTyped

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        int row = usertable1.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select staff to delete!");
            return;
        }

        String Id = usertable1.getValueAt(row, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(this, "Delete this staff?");

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Connection conn = DBConnection.connectDB();
                String sql = "DELETE FROM table_dogs WHERE Id=?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, Id);
                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Deleted!");
                displayUser();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        } // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        int row = usertable1.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a dog first!");
            return;
        }

        // Assuming columns: 0 = Id, 1 = Name, 2 = Breed, 3 = Gender, 4 = Status
        String Id = usertable1.getValueAt(row, 0).toString();
        String Name = usertable1.getValueAt(row, 1).toString();
        String Breed = usertable1.getValueAt(row, 2).toString();
        String Gender = usertable1.getValueAt(row, 3).toString();
        String Status = usertable1.getValueAt(row, 4).toString();

        new adddog(Id, Name, Breed, Gender, Status).setVisible(true);
        this.dispose(); // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void searchTextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchTextActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchTextActionPerformed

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
            java.util.logging.Logger.getLogger(dogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(dogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(dogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(dogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new dogs().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton customer;
    private javax.swing.JButton customer1;
    private javax.swing.JButton dashboard;
    private javax.swing.JButton dashboard1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton reports1;
    private javax.swing.JButton reports2;
    private javax.swing.JButton search;
    private javax.swing.JTextField searchText;
    private javax.swing.JTable usertable1;
    // End of variables declaration//GEN-END:variables

    
}
