/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package crm_system;

import java.sql.*;
import javax.swing.JOptionPane;
public class SUPPLIERS extends javax.swing.JFrame {
        
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SUPPLIERS.class.getName());

    /**
     * Creates new form CUSTOMER
     */
        Connection con;
    Statement st;
    ResultSet rs;

    public SUPPLIERS() {
        initComponents();
        setLocationRelativeTo(null);
        txtid.setEditable(false);
        loadData();
    }

    private void loadData() {
        try {
            if (con == null || con.isClosed()) {
                con = DBConnection.getConnection();
            }
            st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                                     ResultSet.CONCUR_READ_ONLY);
            rs = st.executeQuery("SELECT * FROM suppliers");
            if (rs.first()) {
                showRecord();
            } else {
                clearFields();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void showRecord() {
        try {
            txtid.setText(String.valueOf(rs.getInt("supplier_id")));
            txtsuppliername.setText(rs.getString("supplier_name"));
            txtcontactperson.setText(rs.getString("contact_person"));
            txtemail.setText(rs.getString("email"));
            txtphonenumber.setText(rs.getString("phone"));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        txtid.setText("");
        txtsuppliername.setText("");
        txtcontactperson.setText("");
        txtemail.setText("");
        txtphonenumber.setText("");
    }

    private boolean goToId(int id) {
        try {
            rs.beforeFirst();
            while (rs.next()) {
                if (rs.getInt("supplier_id") == id) {
                    showRecord();
                    return true;
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
        return false;
       

    
            }
        

    
        
  

    
        
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jblcontactperson = new javax.swing.JLabel();
        jblsuppliername = new javax.swing.JLabel();
        btnsave = new javax.swing.JButton();
        btnexit = new javax.swing.JButton();
        jblemail = new javax.swing.JLabel();
        jblid = new javax.swing.JLabel();
        btnnew = new javax.swing.JButton();
        btnfind = new javax.swing.JButton();
        jblphonenumber = new javax.swing.JLabel();
        txtemail = new javax.swing.JTextField();
        txtphonenumber = new javax.swing.JTextField();
        txtid = new javax.swing.JTextField();
        txtsuppliername = new javax.swing.JTextField();
        txtcontactperson = new javax.swing.JTextField();
        btndelete = new javax.swing.JButton();
        btnfirst = new javax.swing.JButton();
        btnprevious = new javax.swing.JButton();
        btnnext = new javax.swing.JButton();
        btnlast = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jblcontactperson.setText("CONTACT PERSON");

        jblsuppliername.setText("SUPPLIER NAME");

        btnsave.setText("SAVE");
        btnsave.addActionListener(this::btnsaveActionPerformed);

        btnexit.setText("EXIT");
        btnexit.addActionListener(this::btnexitActionPerformed);

        jblemail.setText("EMAIL");

        jblid.setText("ID");

        btnnew.setText("NEW");
        btnnew.addActionListener(this::btnnewActionPerformed);

        btnfind.setText("FIND");
        btnfind.addActionListener(this::btnfindActionPerformed);

        jblphonenumber.setText("PHONE NUMBER");

        txtemail.addActionListener(this::txtemailActionPerformed);

        txtsuppliername.addActionListener(this::txtsuppliernameActionPerformed);

        btndelete.setText("DELETE");
        btndelete.addActionListener(this::btndeleteActionPerformed);

        btnfirst.setText("FIRST");
        btnfirst.addActionListener(this::btnfirstActionPerformed);

        btnprevious.setText("PREVIOUS");
        btnprevious.addActionListener(this::btnpreviousActionPerformed);

        btnnext.setText("NEXT");
        btnnext.addActionListener(this::btnnextActionPerformed);

        btnlast.setText("LAST");
        btnlast.addActionListener(this::btnlastActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnfirst)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 9, Short.MAX_VALUE)
                        .addComponent(btnprevious)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnnext)
                        .addGap(12, 12, 12)
                        .addComponent(btnlast, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnnew, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 6, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                .addComponent(jblsuppliername, javax.swing.GroupLayout.DEFAULT_SIZE, 117, Short.MAX_VALUE)
                                                .addComponent(jblid, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                            .addComponent(jblcontactperson))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtsuppliername)
                                            .addComponent(txtid)
                                            .addComponent(txtcontactperson)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jblphonenumber)
                                            .addComponent(jblemail, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(39, 39, 39)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtphonenumber, javax.swing.GroupLayout.DEFAULT_SIZE, 143, Short.MAX_VALUE)
                                            .addComponent(txtemail))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(btnsave)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btndelete)
                                .addGap(32, 32, 32)
                                .addComponent(btnfind)
                                .addGap(29, 29, 29)))
                        .addComponent(btnexit)
                        .addGap(15, 15, 15))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jblid)
                    .addComponent(txtid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jblsuppliername)
                    .addComponent(txtsuppliername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jblcontactperson)
                    .addComponent(txtcontactperson, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jblphonenumber)
                    .addComponent(txtphonenumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtemail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jblemail))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 65, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnprevious, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnnext, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnfirst)
                        .addComponent(btnlast)
                        .addComponent(btnnew)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnsave)
                    .addComponent(btnexit)
                    .addComponent(btndelete)
                    .addComponent(btnfind))
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void btnsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsaveActionPerformed
        
        String name    = txtsuppliername.getText().trim();
        String contact = txtcontactperson.getText().trim();
        String email   = txtemail.getText().trim();
        String phone   = txtphonenumber.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Supplier name is required");
            return;
        }

        try {
            if (txtid.getText().isEmpty()) {
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO suppliers (supplier_name, contact_person, phone, email) VALUES (?, ?, ?, ?)");
                ps.setString(1, name);
                ps.setString(2, contact);
                ps.setString(3, phone);
                ps.setString(4, email);
                ps.executeUpdate();
                loadData();
                rs.last();
                showRecord();
                JOptionPane.showMessageDialog(this, "Supplier saved");
            } else {
                int id = Integer.parseInt(txtid.getText());
                PreparedStatement ps = con.prepareStatement(
                    "UPDATE suppliers SET supplier_name=?, contact_person=?, phone=?, email=? WHERE supplier_id=?");
                ps.setString(1, name);
                ps.setString(2, contact);
                ps.setString(3, phone);
                ps.setString(4, email);
                ps.setInt(5, id);
                ps.executeUpdate();
                loadData();
                goToId(id);
                JOptionPane.showMessageDialog(this, "Supplier updated");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
            

            

       
            
    }//GEN-LAST:event_btnsaveActionPerformed

    private void btnexitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnexitActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnexitActionPerformed

    private void btnnewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnnewActionPerformed
        clearFields();
        txtsuppliername.requestFocus();
    }//GEN-LAST:event_btnnewActionPerformed

    private void btnfindActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnfindActionPerformed
        String input = JOptionPane.showInputDialog(this, "Enter the Customer ID to find:");
        if (input == null || input.trim().isEmpty()) {
            return;
        }

        try {
            int id = Integer.parseInt(input.trim());
             if (!goToId(id)) {
                JOptionPane.showMessageDialog(this, "No customer with that ID");
                loadData();
        }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "The ID must be a number");
    }
    }//GEN-LAST:event_btnfindActionPerformed

    private void txtsuppliernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsuppliernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtsuppliernameActionPerformed

    private void txtemailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtemailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtemailActionPerformed

    private void btnfirstActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnfirstActionPerformed

        try {
            if (rs.first()) {
            showRecord();
        }
    }  catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
        
    }//GEN-LAST:event_btnfirstActionPerformed

    private void btnpreviousActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnpreviousActionPerformed
        try {
        if (!rs.isFirst() && rs.previous()) {
            showRecord();
        } else {
            JOptionPane.showMessageDialog(this, "This is the first record");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_btnpreviousActionPerformed

    private void btnnextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnnextActionPerformed
        try {
        if (!rs.isLast() && rs.next()) {
            showRecord();
        } else {
            JOptionPane.showMessageDialog(this, "This is the last record");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_btnnextActionPerformed

    private void btnlastActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlastActionPerformed
        try {
        if (rs.last()) {
            showRecord();
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_btnlastActionPerformed

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed
        if (txtid.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "No customer selected");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
            "Delete this customer?", "Confirm", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try {
        int id = Integer.parseInt(txtid.getText());
        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM suppliers WHERE supplier_id = ?");
        ps.setInt(1, id);
        ps.executeUpdate();
        loadData();
        JOptionPane.showMessageDialog(this, "Customer deleted");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_btndeleteActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btndelete;
    private javax.swing.JButton btnexit;
    private javax.swing.JButton btnfind;
    private javax.swing.JButton btnfirst;
    private javax.swing.JButton btnlast;
    private javax.swing.JButton btnnew;
    private javax.swing.JButton btnnext;
    private javax.swing.JButton btnprevious;
    private javax.swing.JButton btnsave;
    private javax.swing.JLabel jblcontactperson;
    private javax.swing.JLabel jblemail;
    private javax.swing.JLabel jblid;
    private javax.swing.JLabel jblphonenumber;
    private javax.swing.JLabel jblsuppliername;
    private javax.swing.JTextField txtcontactperson;
    private javax.swing.JTextField txtemail;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txtphonenumber;
    private javax.swing.JTextField txtsuppliername;
    // End of variables declaration//GEN-END:variables
}
