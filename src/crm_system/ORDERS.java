/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package crm_system;

import java.sql.*;
import javax.swing.JOptionPane;
public class ORDERS extends javax.swing.JFrame {
        
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ORDERS.class.getName());

    /**
     * Creates new form ORDERS
     */
        Connection con;
    Statement st;
    ResultSet rs;

    public ORDERS() {
        initComponents();
        setLocationRelativeTo(null);
        txtid.setEditable(false);
        txtorderdate.setEditable(false);
        loadData();
    }

        private void loadData() {
        try {
            if (con == null || con.isClosed()) {
                con = DBConnection.getConnection();
            }
            fillCombo(cmbcustomer,
                "SELECT customer_id, CONCAT(first_name, ' ', last_name) FROM customers");

            st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                                     ResultSet.CONCUR_READ_ONLY);
            rs = st.executeQuery("SELECT * FROM orders");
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
            txtid.setText(String.valueOf(rs.getInt("order_id")));
            selectItem(cmbcustomer, rs.getInt("customer_id"));
            txtorderdate.setText(rs.getString("order_date"));
            cmbstatus.setSelectedItem(rs.getString("order_status"));
            txttotal.setText(rs.getString("total_amount"));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        txtid.setText("");
        cmbcustomer.setSelectedIndex(-1);
        txtorderdate.setText("");
        cmbstatus.setSelectedIndex(0);
        txttotal.setText("0");
    }

    private boolean goToId(int id) {
        try {
            rs.beforeFirst();
            while (rs.next()) {
                if (rs.getInt("order_id") == id) {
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

        jblorderdate = new javax.swing.JLabel();
        btnsave = new javax.swing.JButton();
        btnexit = new javax.swing.JButton();
        jbltotal = new javax.swing.JLabel();
        jblid = new javax.swing.JLabel();
        btnnew = new javax.swing.JButton();
        btnfind = new javax.swing.JButton();
        txttotal = new javax.swing.JTextField();
        txtid = new javax.swing.JTextField();
        txtorderdate = new javax.swing.JTextField();
        btndelete = new javax.swing.JButton();
        btnfirst = new javax.swing.JButton();
        btnprevious = new javax.swing.JButton();
        btnnext = new javax.swing.JButton();
        btnlast = new javax.swing.JButton();
        cmbcustomer = new javax.swing.JComboBox<>();
        cmbstatus = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jblorderdate.setText("ORDER DATE");

        btnsave.setText("SAVE");
        btnsave.addActionListener(this::btnsaveActionPerformed);

        btnexit.setText("EXIT");
        btnexit.addActionListener(this::btnexitActionPerformed);

        jbltotal.setText("TOTAL");

        jblid.setText("ID");

        btnnew.setText("NEW");
        btnnew.addActionListener(this::btnnewActionPerformed);

        btnfind.setText("FIND");
        btnfind.addActionListener(this::btnfindActionPerformed);

        txttotal.addActionListener(this::txttotalActionPerformed);

        txtorderdate.addActionListener(this::txtorderdateActionPerformed);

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

        cmbcustomer.addActionListener(this::cmbcustomerActionPerformed);

        cmbstatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pending", "Shipped", "Delivered", "Cancelled" }));

        jLabel1.setText("CUSTOMER");

        jLabel2.setText("STATUS");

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
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jblorderdate, javax.swing.GroupLayout.DEFAULT_SIZE, 117, Short.MAX_VALUE)
                                    .addComponent(jblid, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtorderdate)
                                    .addComponent(txtid)
                                    .addComponent(txttotal))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGap(8, 8, 8)
                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(68, 68, 68)
                                        .addComponent(cmbcustomer, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(cmbstatus, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addComponent(btnexit)
                        .addGap(15, 15, 15))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jbltotal, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jblorderdate)
                    .addComponent(txtorderdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbltotal)
                    .addComponent(txttotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbcustomer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbstatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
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
            ComboItem customer = (ComboItem) cmbcustomer.getSelectedItem();
        String status = (String) cmbstatus.getSelectedItem();

        if (customer == null) {
            JOptionPane.showMessageDialog(this, "Please choose a customer");
            return;
        }

        try {
            double total = Double.parseDouble(txttotal.getText().trim());

            if (txtid.getText().isEmpty()) {
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO orders (customer_id, order_status, total_amount) VALUES (?, ?, ?)");
                ps.setInt(1, customer.getId());
                ps.setString(2, status);
                ps.setDouble(3, total);
                ps.executeUpdate();
                loadData();
                rs.last();
                showRecord();
                JOptionPane.showMessageDialog(this, "Order saved");
            } else {
                int id = Integer.parseInt(txtid.getText());
                PreparedStatement ps = con.prepareStatement(
                    "UPDATE orders SET customer_id=?, order_status=?, total_amount=? WHERE order_id=?");
                ps.setInt(1, customer.getId());
                ps.setString(2, status);
                ps.setDouble(3, total);
                ps.setInt(4, id);
                ps.executeUpdate();
                loadData();
                goToId(id);
                JOptionPane.showMessageDialog(this, "Order updated");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Total must be a number");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }          
            
    }//GEN-LAST:event_btnsaveActionPerformed

    private void btnexitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnexitActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnexitActionPerformed

    private void btnnewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnnewActionPerformed
        clearFields();
        cmbcustomer.requestFocus();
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

    private void txtorderdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtorderdateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtorderdateActionPerformed

    private void txttotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttotalActionPerformed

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
            JOptionPane.showMessageDialog(this, "No order selected");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete this order? Its items, payment and shipping record will be deleted too.",
                "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int id = Integer.parseInt(txtid.getText());
            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM orders WHERE order_id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
            loadData();
            JOptionPane.showMessageDialog(this, "Order deleted");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
        
        
    

    
    
    }//GEN-LAST:event_btndeleteActionPerformed

    private void cmbcustomerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbcustomerActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbcustomerActionPerformed

    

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
    private javax.swing.JComboBox<ComboItem> cmbcustomer;
    private javax.swing.JComboBox<String> cmbstatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jblid;
    private javax.swing.JLabel jblorderdate;
    private javax.swing.JLabel jbltotal;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txtorderdate;
    private javax.swing.JTextField txttotal;
    // End of variables declaration//GEN-END:variables
}
