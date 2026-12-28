/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package crm_system;

import java.sql.*;
import javax.swing.JOptionPane;
public class PAYMENTS extends javax.swing.JFrame {
        
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PAYMENTS.class.getName());

    /**
     * Creates new form ORDERS
     */
        Connection con;
    Statement st;
    ResultSet rs;

    public PAYMENTS() {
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
            fillCombo(cmborder,
                "SELECT o.order_id, CONCAT('Order ', o.order_id, ' - ', c.first_name, ' ', c.last_name) "
              + "FROM orders o JOIN customers c ON o.customer_id = c.customer_id");

            st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                                     ResultSet.CONCUR_READ_ONLY);
            rs = st.executeQuery("SELECT * FROM payments");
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
            txtid.setText(String.valueOf(rs.getInt("payment_id")));
            selectItem(cmborder, rs.getInt("order_id"));
            java.sql.Timestamp ts = rs.getTimestamp("payment_date");
            dcpaymentdate.setDate(ts == null ? null : new java.util.Date(ts.getTime()));
            cmbmethod.setSelectedItem(rs.getString("payment_method"));
            txtamount.setText(rs.getString("amount"));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        txtid.setText("");
        cmborder.setSelectedIndex(-1);
        dcpaymentdate.setDate(new java.util.Date());   // today's date by default
        cmbmethod.setSelectedIndex(0);
        txtamount.setText("");
    }

    private boolean goToId(int id) {
        try {
            rs.beforeFirst();
            while (rs.next()) {
                if (rs.getInt("payment_id") == id) {
                    showRecord();
                    return true;
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
        return false;
    }
    // Fills a combo box from a query. Column 1 = the id, column 2 = the text to show
    private void fillCombo(javax.swing.JComboBox<ComboItem> combo, String sql) {
        try {
            combo.removeAllItems();
            Statement s = con.createStatement();
            ResultSet r = s.executeQuery(sql);
            while (r.next()) {
                combo.addItem(new ComboItem(r.getInt(1), r.getString(2)));
            }
            r.close();
            s.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // Selects the combo item that has this id
    private void selectItem(javax.swing.JComboBox<ComboItem> combo, int id) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).getId() == id) {
                combo.setSelectedIndex(i);
                return;
            }
        }
        combo.setSelectedIndex(-1);
    }

    
                    

    
        
  

    
        
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnsave = new javax.swing.JButton();
        btnexit = new javax.swing.JButton();
        jblamount = new javax.swing.JLabel();
        jblid = new javax.swing.JLabel();
        btnnew = new javax.swing.JButton();
        btnfind = new javax.swing.JButton();
        txtamount = new javax.swing.JTextField();
        txtid = new javax.swing.JTextField();
        btndelete = new javax.swing.JButton();
        btnfirst = new javax.swing.JButton();
        btnprevious = new javax.swing.JButton();
        btnnext = new javax.swing.JButton();
        btnlast = new javax.swing.JButton();
        cmborder = new javax.swing.JComboBox<>();
        cmbmethod = new javax.swing.JComboBox<>();
        jblorder = new javax.swing.JLabel();
        jblmethod = new javax.swing.JLabel();
        dcpaymentdate = new com.toedter.calendar.JDateChooser();
        jblpaymentdate = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        btnsave.setText("SAVE");
        btnsave.addActionListener(this::btnsaveActionPerformed);

        btnexit.setText("EXIT");
        btnexit.addActionListener(this::btnexitActionPerformed);

        jblamount.setText("AMOUNT");

        jblid.setText("ID");

        btnnew.setText("NEW");
        btnnew.addActionListener(this::btnnewActionPerformed);

        btnfind.setText("FIND");
        btnfind.addActionListener(this::btnfindActionPerformed);

        txtamount.addActionListener(this::txtamountActionPerformed);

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

        cmborder.addActionListener(this::cmborderActionPerformed);

        cmbmethod.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cash on Delivery", "Credit Card", "Mobile Money", "Bank Transfer" }));

        jblorder.setText("ORDER");

        jblmethod.setText("METHOD");

        jblpaymentdate.setText("PAYMENT DATE");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnfirst)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addComponent(btnprevious)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnnext)
                        .addGap(12, 12, 12)
                        .addComponent(btnlast, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnnew, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 13, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(btnsave)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btndelete)
                                .addGap(32, 32, 32)
                                .addComponent(btnfind)
                                .addGap(29, 29, 29))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jblorder, javax.swing.GroupLayout.DEFAULT_SIZE, 61, Short.MAX_VALUE)
                                    .addComponent(jblmethod, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(68, 68, 68)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cmborder, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cmbmethod, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jblid, javax.swing.GroupLayout.DEFAULT_SIZE, 117, Short.MAX_VALUE)
                                    .addComponent(jblpaymentdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtid)
                                    .addComponent(txtamount)
                                    .addComponent(dcpaymentdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addComponent(btnexit)
                        .addGap(15, 15, 15))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jblamount, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jblid)
                    .addComponent(txtid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(dcpaymentdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jblpaymentdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jblamount)
                    .addComponent(txtamount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmborder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jblorder, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbmethod, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jblmethod, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 60, Short.MAX_VALUE)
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
            ComboItem order = (ComboItem) cmborder.getSelectedItem();
        String method   = (String) cmbmethod.getSelectedItem();
        java.util.Date chosen = dcpaymentdate.getDate();

        if (order == null) {
            JOptionPane.showMessageDialog(this, "Please choose an order");
            return;
        }
        if (chosen == null) {
            JOptionPane.showMessageDialog(this, "Please pick a payment date");
            return;
        }

        try {
            double amount = Double.parseDouble(txtamount.getText().trim());
            java.sql.Timestamp when = new java.sql.Timestamp(chosen.getTime());

            if (txtid.getText().isEmpty()) {
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO payments (order_id, payment_date, amount, payment_method) VALUES (?, ?, ?, ?)");
                ps.setInt(1, order.getId());
                ps.setTimestamp(2, when);
                ps.setDouble(3, amount);
                ps.setString(4, method);
                ps.executeUpdate();
                loadData();
                rs.last();
                showRecord();
                JOptionPane.showMessageDialog(this, "Payment saved");
            } else {
                int id = Integer.parseInt(txtid.getText());
                PreparedStatement ps = con.prepareStatement(
                    "UPDATE payments SET order_id=?, payment_date=?, amount=?, payment_method=? WHERE payment_id=?");
                ps.setInt(1, order.getId());
                ps.setTimestamp(2, when);
                ps.setDouble(3, amount);
                ps.setString(4, method);
                ps.setInt(5, id);
                ps.executeUpdate();
                loadData();
                goToId(id);
                JOptionPane.showMessageDialog(this, "Payment updated");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Amount must be a number");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
        
               
            
    }//GEN-LAST:event_btnsaveActionPerformed

    private void btnexitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnexitActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnexitActionPerformed

    private void btnnewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnnewActionPerformed
        clearFields();
        cmborder.requestFocus();
    }//GEN-LAST:event_btnnewActionPerformed

    private void btnfindActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnfindActionPerformed
        String input = JOptionPane.showInputDialog(this, "Enter the PRODUCT ID to find:");

        if (input == null || input.trim().isEmpty()) {
            return;
    }

        try {
            int id = Integer.parseInt(input.trim());

        if (!goToId(id)) {
            JOptionPane.showMessageDialog(this, "No PRODUCT with that ID");
            loadData();
        }

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "The ID must be a number");
    }

    }//GEN-LAST:event_btnfindActionPerformed

    private void txtamountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtamountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtamountActionPerformed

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
            JOptionPane.showMessageDialog(this, "No payment selected");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete this payment?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int id = Integer.parseInt(txtid.getText());
            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM payments WHERE payment_id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
            loadData();
            JOptionPane.showMessageDialog(this, "Payment deleted");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
        
        
        
    

    
    
    }//GEN-LAST:event_btndeleteActionPerformed

    private void cmborderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmborderActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmborderActionPerformed

    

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
    private javax.swing.JComboBox<String> cmbmethod;
    private javax.swing.JComboBox<ComboItem> cmborder;
    private com.toedter.calendar.JDateChooser dcpaymentdate;
    private javax.swing.JLabel jblamount;
    private javax.swing.JLabel jblid;
    private javax.swing.JLabel jblmethod;
    private javax.swing.JLabel jblorder;
    private javax.swing.JLabel jblpaymentdate;
    private javax.swing.JTextField txtamount;
    private javax.swing.JTextField txtid;
    // End of variables declaration//GEN-END:variables
}
