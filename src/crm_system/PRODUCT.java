/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package crm_system;

import java.sql.*;
import javax.swing.JOptionPane;
public class PRODUCT extends javax.swing.JFrame {
        
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PRODUCT.class.getName());

    /**
     * Creates new form PRODUCT
     */
        Connection con;
    Statement st;
    ResultSet rs;
        String imagePath = null;

    public PRODUCT() {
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
            fillCombo(cmbcategory, "SELECT category_id, category_name FROM categories");
            fillCombo(cmbsupplier, "SELECT supplier_id, supplier_name FROM suppliers");

            st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                                     ResultSet.CONCUR_READ_ONLY);
            rs = st.executeQuery("SELECT * FROM products");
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
            txtid.setText(String.valueOf(rs.getInt("product_id")));
            txtproductname.setText(rs.getString("product_name"));
            selectItem(cmbcategory, rs.getInt("category_id"));
            selectItem(cmbsupplier, rs.getInt("supplier_id"));
            txtprice.setText(rs.getString("price"));
            txtstock.setText(rs.getString("stock_quantity"));
            showImage(rs.getString("image_path"));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

        private void clearFields() {
        txtid.setText("");
        txtproductname.setText("");
        cmbcategory.setSelectedIndex(-1);
        cmbsupplier.setSelectedIndex(-1);
        txtprice.setText("");
        txtstock.setText("");
                showImage(null);
    }

    private boolean goToId(int id) {
        try {
            rs.beforeFirst();
            while (rs.next()) {
                if (rs.getInt("product_id") == id) {
                    showRecord();
                    return true;
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
        return false;
    }
    
        private void showImage(String path) {
        imagePath = path;
        if (path == null || path.trim().isEmpty()) {
            lblimage.setIcon(null);
            lblimage.setText("No image");
            return;
        }
        java.io.File f = new java.io.File(path);
        if (!f.exists()) {
            lblimage.setIcon(null);
            lblimage.setText("Image not found");
            return;
        }
        javax.swing.ImageIcon icon = new javax.swing.ImageIcon(path);
        java.awt.Image scaled = icon.getImage().getScaledInstance(150, 150, java.awt.Image.SCALE_SMOOTH);
        lblimage.setText("");
        lblimage.setIcon(new javax.swing.ImageIcon(scaled));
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

        jblproductname = new javax.swing.JLabel();
        btnsave = new javax.swing.JButton();
        btnexit = new javax.swing.JButton();
        jblprice = new javax.swing.JLabel();
        jblid = new javax.swing.JLabel();
        btnnew = new javax.swing.JButton();
        btnfind = new javax.swing.JButton();
        txtprice = new javax.swing.JTextField();
        txtid = new javax.swing.JTextField();
        txtproductname = new javax.swing.JTextField();
        btndelete = new javax.swing.JButton();
        btnfirst = new javax.swing.JButton();
        btnprevious = new javax.swing.JButton();
        btnnext = new javax.swing.JButton();
        btnlast = new javax.swing.JButton();
        txtstock = new javax.swing.JTextField();
        jblstock = new javax.swing.JLabel();
        cmbcategory = new javax.swing.JComboBox<>();
        cmbsupplier = new javax.swing.JComboBox<>();
        lblimage = new javax.swing.JLabel();
        btnbrowse = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jblproductname.setText("PRODUCT NAME");

        btnsave.setText("SAVE");
        btnsave.addActionListener(this::btnsaveActionPerformed);

        btnexit.setText("EXIT");
        btnexit.addActionListener(this::btnexitActionPerformed);

        jblprice.setText("PRICE");

        jblid.setText("ID");

        btnnew.setText("NEW");
        btnnew.addActionListener(this::btnnewActionPerformed);

        btnfind.setText("FIND");
        btnfind.addActionListener(this::btnfindActionPerformed);

        txtprice.addActionListener(this::txtpriceActionPerformed);

        txtproductname.addActionListener(this::txtproductnameActionPerformed);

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

        jblstock.setText("STOCK");

        cmbcategory.addActionListener(this::cmbcategoryActionPerformed);

        cmbsupplier.addActionListener(this::cmbsupplierActionPerformed);

        lblimage.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblimage.setText("No image\n");
        lblimage.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblimage.setPreferredSize(new java.awt.Dimension(150, 150));

        btnbrowse.setText("BROWSE IMAGE");
        btnbrowse.addActionListener(this::btnbrowseActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnfirst)
                        .addGap(18, 18, 18)
                        .addComponent(btnprevious)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnnext)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnlast, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnnew, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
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
                                    .addComponent(jblproductname, javax.swing.GroupLayout.DEFAULT_SIZE, 117, Short.MAX_VALUE)
                                    .addComponent(jblid, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtproductname)
                                    .addComponent(txtid)
                                    .addComponent(txtprice)
                                    .addComponent(txtstock))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addComponent(btnexit)
                        .addGap(15, 15, 15))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cmbcategory, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cmbsupplier, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(68, 68, 68))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jblprice, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jblstock, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblimage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnbrowse))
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
                    .addComponent(jblproductname)
                    .addComponent(txtproductname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jblprice)
                    .addComponent(txtprice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jblstock, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtstock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbcategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbsupplier, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblimage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnbrowse)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnfirst)
                    .addComponent(btnprevious, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnnext, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnlast)
                    .addComponent(btnnew))
                .addGap(9, 9, 9)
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
            
        String name = txtproductname.getText().trim();
        ComboItem category = (ComboItem) cmbcategory.getSelectedItem();
        ComboItem supplier = (ComboItem) cmbsupplier.getSelectedItem();

        if (name.isEmpty() || txtprice.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Product name and price are required");
            return;
        }
        if (category == null || supplier == null) {
            JOptionPane.showMessageDialog(this, "Please choose a category and a supplier");
            return;
        }

        try {
            double price = Double.parseDouble(txtprice.getText().trim());
            int stock    = Integer.parseInt(txtstock.getText().trim());

            if (txtid.getText().isEmpty()) {
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO products (product_name, category_id, supplier_id, price, stock_quantity, image_path) VALUES (?, ?, ?, ?, ?, ?)");
                ps.setString(1, name);
                ps.setInt(2, category.getId());
                ps.setInt(3, supplier.getId());
                ps.setDouble(4, price);
                ps.setInt(5, stock);
                ps.setString(6, imagePath);
                ps.executeUpdate();
                loadData();
                rs.last();
                showRecord();
                JOptionPane.showMessageDialog(this, "Product saved");
            } else {
                int id = Integer.parseInt(txtid.getText());
                PreparedStatement ps = con.prepareStatement(
                    "UPDATE products SET product_name=?, category_id=?, supplier_id=?, price=?, stock_quantity=?, image_path=? WHERE product_id=?");
                ps.setString(1, name);
                ps.setInt(2, category.getId());
                ps.setInt(3, supplier.getId());
                ps.setDouble(4, price);
                ps.setInt(5, stock);
                ps.setString(6, imagePath);
                ps.setInt(7, id);
                ps.executeUpdate();
                loadData();
                goToId(id);
                JOptionPane.showMessageDialog(this, "Product updated");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Price and stock must be numbers");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnsaveActionPerformed

    private void btnexitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnexitActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnexitActionPerformed

    private void btnnewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnnewActionPerformed
        clearFields();
        txtproductname.requestFocus();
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

    private void txtproductnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtproductnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtproductnameActionPerformed

    private void txtpriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtpriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtpriceActionPerformed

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
            JOptionPane.showMessageDialog(this, "No product selected");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete this product?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int id = Integer.parseInt(txtid.getText());
            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM products WHERE product_id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
            loadData();
            JOptionPane.showMessageDialog(this, "Product deleted");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    

    
    
    }//GEN-LAST:event_btndeleteActionPerformed

    private void cmbcategoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbcategoryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbcategoryActionPerformed

    private void cmbsupplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbsupplierActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbsupplierActionPerformed

    private void btnbrowseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbrowseActionPerformed
        javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
        chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "Images", "jpg", "jpeg", "png", "gif"));
        if (chooser.showOpenDialog(this) == javax.swing.JFileChooser.APPROVE_OPTION) {
            showImage(chooser.getSelectedFile().getAbsolutePath());
        }
        
    }//GEN-LAST:event_btnbrowseActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnbrowse;
    private javax.swing.JButton btndelete;
    private javax.swing.JButton btnexit;
    private javax.swing.JButton btnfind;
    private javax.swing.JButton btnfirst;
    private javax.swing.JButton btnlast;
    private javax.swing.JButton btnnew;
    private javax.swing.JButton btnnext;
    private javax.swing.JButton btnprevious;
    private javax.swing.JButton btnsave;
    private javax.swing.JComboBox<ComboItem> cmbcategory;
    private javax.swing.JComboBox<ComboItem> cmbsupplier;
    private javax.swing.JLabel jblid;
    private javax.swing.JLabel jblprice;
    private javax.swing.JLabel jblproductname;
    private javax.swing.JLabel jblstock;
    private javax.swing.JLabel lblimage;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txtprice;
    private javax.swing.JTextField txtproductname;
    private javax.swing.JTextField txtstock;
    // End of variables declaration//GEN-END:variables
}
