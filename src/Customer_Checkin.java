/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.awt.Color;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import net.proteanit.sql.DbUtils;

/**
 *
 * @author KCT
 */
public class Customer_Checkin extends javax.swing.JFrame {
     
       

    Connection con = null;
    Statement st = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    

    public Customer_Checkin() throws SQLException {
        initComponents();
       
        this.setLocationRelativeTo(this);
        
        
        
        SimpleDateFormat obj = new SimpleDateFormat("yyyy/MM/dd");
        Date date = new Date();
        txtdate.setText(obj.format(date));
        
       
        try {
        String url = "jdbc:mysql://localhost:3306/hotel_management";
        con = DriverManager.getConnection(url, "root", ""); // now con is initialized

    } catch (Exception e) {
        e.printStackTrace();
    }
        
      

    Abdi(); // Hadda con waa la initialize gareeyay
    
    //  Ku dar event handler comboroomnumber si loo hubiyo status
        comboroomnumber.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    String selectedRoom = comboroomnumber.getSelectedItem().toString();

                    try {
                        PreparedStatement pst = con.prepareStatement(
                            "SELECT status FROM customer WHERE roomnumber = ? ORDER BY id DESC LIMIT 1"
                        );
                        pst.setString(1, selectedRoom);
                        ResultSet rs = pst.executeQuery();

                        if (rs.next()) {
                            String status = rs.getString("status");
                            if (status == null || !status.equalsIgnoreCase("check-out")) {
                             //   lblRoomStatus.setText("Status: BOOKED");
                             //   lblRoomStatus.setForeground(Color.RED);
                                Btn_Chech.setEnabled(false); // Disable Save button
                            } else {
                             //   lblRoomStatus.setText("Status: AVAILABLE");
                             //   lblRoomStatus.setForeground(new Color(0, 128, 0));
                                Btn_Chech.setEnabled(true); // Enable Save
                            }
                        } else {
                           // lblRoomStatus.setText("Status: AVAILABLE");
                           // lblRoomStatus.setForeground(new Color(0, 128, 0));
                            Btn_Chech.setEnabled(true);
                        }

                        rs.close();
                        pst.close();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error checking room status: " + ex.getMessage());
                    }
                }
            }
        });
        
        

 


}

   
 public void Abdi() {
    try {
        // Modified query to select all rooms (without status filter)
        PreparedStatement pst = con.prepareStatement(
            "SELECT * FROM room WHERE bed=? AND roomtype=?"
        );
        
        pst.setString(1, combobed.getSelectedItem().toString());
        pst.setString(2, comboroomtype.getSelectedItem().toString());

        ResultSet rs = pst.executeQuery();

        comboroomnumber.removeAllItems(); // Clear old data

        while (rs.next()) {
            comboroomnumber.addItem(rs.getString("roomnumber"));
        }

        rs.close();

        // Step 2: Get price for the first room (if available)
        if (comboroomnumber.getItemCount() > 0) {
            pst = con.prepareStatement(
                "SELECT price FROM room WHERE roomnumber=?"
            );
            pst.setString(1, comboroomnumber.getItemAt(0).toString());
            rs = pst.executeQuery();

            if (rs.next()) {
                txtprice.setText(rs.getString("price"));
            }

            rs.close();
        }

        pst.close();
    } catch (SQLException ex) {
        Logger.getLogger(Customer_Checkin.class.getName()).log(Level.SEVERE, null, ex);
    }
}
  

        

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtname = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtmobilenumber = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtnat = new javax.swing.JTextField();
        combogender = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtdate = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        combobed = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        comboroomtype = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtprice = new javax.swing.JTextField();
        Btn_Chech = new javax.swing.JButton();
        Btn_clear = new javax.swing.JButton();
        comboroomnumber = new javax.swing.JComboBox<>();
        txtadhar = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        Search = new javax.swing.JButton();
        txtsearch = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel2.setBackground(new java.awt.Color(0, 102, 102));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Customer Name");

        txtname.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Mobile Number");

        txtmobilenumber.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        txtmobilenumber.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmobilenumberActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Gender");

        txtnat.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N

        combogender.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        combogender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female", " " }));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Nationality");

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("ID Number");

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Check in Date");

        txtdate.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Bed Type");

        combobed.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        combobed.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Single bed", "Double bed", "Twin Bed" }));
        combobed.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                combobedItemStateChanged(evt);
            }
        });
        combobed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combobedActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Room Type");

        comboroomtype.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        comboroomtype.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Standard Room", "Suite Room", "Deluxe Room", "Executive Room", "VIP Room\t", "Presidential Suite" }));
        comboroomtype.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                comboroomtypeItemStateChanged(evt);
            }
        });
        comboroomtype.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboroomtypeActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Room Number");

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Price");

        txtprice.setEditable(false);
        txtprice.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        txtprice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtpriceActionPerformed(evt);
            }
        });

        Btn_Chech.setBackground(new java.awt.Color(51, 255, 51));
        Btn_Chech.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        Btn_Chech.setForeground(new java.awt.Color(255, 255, 255));
        Btn_Chech.setIcon(new javax.swing.ImageIcon("C:\\Users\\KCT\\Downloads\\check.png")); // NOI18N
        Btn_Chech.setText("Check in Now");
        Btn_Chech.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn_Chech.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn_ChechActionPerformed(evt);
            }
        });

        Btn_clear.setBackground(new java.awt.Color(255, 51, 51));
        Btn_clear.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        Btn_clear.setForeground(new java.awt.Color(255, 255, 255));
        Btn_clear.setText("Clear");
        Btn_clear.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn_clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn_clearActionPerformed(evt);
            }
        });

        comboroomnumber.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        comboroomnumber.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboroomnumberActionPerformed(evt);
            }
        });

        txtadhar.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N

        jButton3.setBackground(new java.awt.Color(0, 0, 255));
        jButton3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setIcon(new javax.swing.ImageIcon("D:\\save,update,delete.search,icons\\updated.png")); // NOI18N
        jButton3.setText("Update");
        jButton3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(0, 0, 255));
        jButton5.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setIcon(new javax.swing.ImageIcon("D:\\save,update,delete.search,icons\\delete.png")); // NOI18N
        jButton5.setText("Delete");
        jButton5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(0, 0, 102));

        jButton1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon("D:\\HMS\\check_7659614.png")); // NOI18N
        jButton1.setText("Customer Check-in");

        jButton4.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jButton4.setIcon(new javax.swing.ImageIcon("D:\\htm_room\\house.png")); // NOI18N
        jButton4.setText("Back To Home");
        jButton4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        Search.setBackground(new java.awt.Color(0, 0, 102));
        Search.setIcon(new javax.swing.ImageIcon("C:\\Users\\KCT\\Downloads\\search (1).png")); // NOI18N
        Search.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchActionPerformed(evt);
            }
        });

        txtsearch.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(98, 98, 98)
                .addComponent(Search)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtsearch, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(57, 57, 57)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtsearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(Search)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(138, 138, 138)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(txtname, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtmobilenumber, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel5)
                                    .addGap(81, 81, 81)))
                            .addComponent(jLabel3)
                            .addComponent(combogender, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtnat, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4)
                            .addComponent(txtadhar, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(128, 128, 128)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtdate, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6)
                            .addComponent(combobed, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel8)
                                .addComponent(comboroomtype, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(comboroomnumber, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel9)
                                .addComponent(jLabel10)
                                .addComponent(txtprice, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel7)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(Btn_Chech)
                        .addGap(32, 32, 32)
                        .addComponent(Btn_clear, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(19, 19, 19)
                        .addComponent(jButton3)
                        .addGap(18, 18, 18)
                        .addComponent(jButton5)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(combogender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(25, 25, 25)
                                .addComponent(txtdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(combobed, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboroomtype, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtprice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtmobilenumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtnat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtadhar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboroomnumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(52, 52, 52)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Btn_Chech)
                    .addComponent(Btn_clear, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton5))
                .addGap(54, 54, 54))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void combobedItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_combobedItemStateChanged
Abdi();        // TODO add your handling code here:
    }//GEN-LAST:event_combobedItemStateChanged

    private void comboroomtypeItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_comboroomtypeItemStateChanged
Abdi();        // TODO add your handling code here:
    }//GEN-LAST:event_comboroomtypeItemStateChanged

    private void Btn_clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_clearActionPerformed
     txtname.setText("");
     txtmobilenumber.setText("");
     txtnat.setText("");
     txtadhar.setText("");
     

        // TODO add your handling code here:
    }//GEN-LAST:event_Btn_clearActionPerformed

    private void Btn_ChechActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn_ChechActionPerformed

         if(txtname.getText().equals("")) {
    txtname.requestFocus();
    JOptionPane.showMessageDialog(this, "All field is required");
}
else if(txtmobilenumber.getText().equals("")) {
    txtmobilenumber.requestFocus();
    JOptionPane.showMessageDialog(this, "All field is required");
}
else if(txtadhar.getText().equals("")) {
    txtadhar.requestFocus();
    JOptionPane.showMessageDialog(this, "All field is required");
}
else if(txtnat.getText().equals("")) {
    txtnat.requestFocus();
    JOptionPane.showMessageDialog(this, "All field is required");
}
else {
    try {
        // 1. Hel room number la doortay
        String roomNumber = comboroomnumber.getSelectedItem().toString();

        // 2. Check haddii roomkan uu hadda "booked" yahay
        PreparedStatement checkStmt = con.prepareStatement(
            "SELECT status FROM customer WHERE roomnumber=? ORDER BY id DESC LIMIT 1"
        );
        checkStmt.setString(1, roomNumber);
        ResultSet rs = checkStmt.executeQuery();

        if (rs.next()) {
            String status = rs.getString("status");

            if (status == null || !status.equalsIgnoreCase("check-out")) {
                JOptionPane.showMessageDialog(this, "Room (" + roomNumber + ") Room unavailable – current guest is still checked in");
                return; // jooji diiwaangelinta
            }
        }

        // 3. Haddii roomka banaan yahay, insert samee
        PreparedStatement pet = con.prepareStatement(
            "INSERT INTO customer(name, mobile, gender, id, nationality, indate, roomnumber, roomtype, bed, price, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
        );

        pet.setString(1, txtname.getText());
        pet.setString(2, txtmobilenumber.getText());
        pet.setString(3, combogender.getSelectedItem().toString());
        pet.setString(4, txtadhar.getText());
        pet.setString(5, txtnat.getText());
        pet.setString(6, txtdate.getText());
        pet.setString(7, roomNumber);
        pet.setString(8, comboroomtype.getSelectedItem().toString());
        pet.setString(9, combobed.getSelectedItem().toString());
        pet.setString(10, txtprice.getText());
        pet.setString(11, "check-in");

        pet.executeUpdate();

        JOptionPane.showMessageDialog(this, "Customer Added Successfull!");
       // loadTableData();

        // 4. Update room status table
        PreparedStatement pst = con.prepareStatement("UPDATE room SET status=? WHERE roomnumber=?");
        pst.setString(1, "BOOKED");
        pst.setString(2, roomNumber);
        pst.executeUpdate();

        // 5. Nadiifi foomka
        txtname.setText("");
        txtmobilenumber.setText("");
        txtnat.setText("");
        txtadhar.setText("");
        txtprice.setText("");

        Abdi(); // optional: refresh

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
}


        // TODO add your handling code here:
    }//GEN-LAST:event_Btn_ChechActionPerformed

    private void txtmobilenumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmobilenumberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmobilenumberActionPerformed

    private void SearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchActionPerformed

        
   String roomNumber = txtsearch.getText().trim();

if (roomNumber.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Please enter a Room Number.");
    return;
}

try {
    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_management", "root", "");
    PreparedStatement pst = con.prepareStatement(
        "SELECT * FROM customer WHERE roomnumber = ? AND LOWER(status) = 'check-in'"
    );
    pst.setString(1, roomNumber);
    ResultSet rs = pst.executeQuery();

    if (rs.next()) {
        // ✅ Populate all fields
        txtname.setText(rs.getString("name"));
        txtmobilenumber.setText(rs.getString("mobile"));
        combogender.setSelectedItem(rs.getString("gender"));
        txtnat.setText(rs.getString("nationality"));
        txtadhar.setText(rs.getString("id"));
        txtdate.setText(rs.getString("indate"));

        // ❗ ComboBox values must already be loaded
        comboroomnumber.setSelectedItem(rs.getString("roomnumber"));
        comboroomtype.setSelectedItem(rs.getString("roomtype"));
        combobed.setSelectedItem(rs.getString("bed"));
        txtprice.setText(rs.getString("price"));
    } else {
        JOptionPane.showMessageDialog(this, "No checked-in customer found in Room: " + roomNumber);
    }

} catch (Exception ex) {
    ex.printStackTrace();
    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
}






        // TODO add your handling code here:
    }//GEN-LAST:event_SearchActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed


       Connection con = null;
PreparedStatement pst = null;

try {
    con = dbconn(); // ✅ Hubi in aad connection-ka halkan ku keentay

    String qry = "UPDATE customer SET "
            + "name = ?, "
            + "gender = ?, "
            + "mobile = ?, "
            + "nationality = ?, "
            + "bed = ?, "
            + "roomtype = ?, "
            + "roomnumber = ?, "
            + "price = ? "
            + "WHERE id = ?";

    pst = con.prepareStatement(qry);

    pst.setString(1, txtname.getText());
    pst.setString(2, combogender.getSelectedItem().toString());
    pst.setString(3, txtmobilenumber.getText());
    pst.setString(4, txtnat.getText());
    pst.setString(5, combobed.getSelectedItem().toString());
    pst.setString(6, comboroomtype.getSelectedItem().toString());
    pst.setString(7, comboroomnumber.getSelectedItem().toString());
    pst.setString(8, txtprice.getText());
    pst.setString(9, txtadhar.getText());

    int x = pst.executeUpdate();

    if (x == 1) {
        JOptionPane.showMessageDialog(null, "Update successful");

       // loadTableData();

        // Clear fields
        txtadhar.setText("");
        txtname.setText("");
        combogender.setSelectedIndex(0);
        txtnat.setText("");
        txtprice.setText("");
        txtmobilenumber.setText("");
        comboroomtype.setSelectedIndex(0);
        combobed.setSelectedIndex(0);
        comboroomnumber.setSelectedIndex(0);
    } else {
        JOptionPane.showMessageDialog(null, "Update failed. Customer ID not found.");
    }

} catch (Exception e) {
    e.printStackTrace();
    JOptionPane.showMessageDialog(null, "Error during update: " + e.getMessage());
}


        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed

        Connection con = null;
PreparedStatement pst = null;

try {
    con = dbconn(); // Make sure this returns a valid connection
    
    String roomnumber = comboroomnumber.getSelectedItem() != null 
                        ? comboroomnumber.getSelectedItem().toString().trim() 
                        : "";
    
    if (roomnumber.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Please select a room number to delete.");
        return;
    }

    // First check if the room exists in customer table
    String checkQuery = "SELECT COUNT(*) FROM customer WHERE roomnumber = ?";
    pst = con.prepareStatement(checkQuery);
    pst.setString(1, roomnumber);
    ResultSet rs = pst.executeQuery();
    rs.next();
    int count = rs.getInt(1);
    rs.close();
    
    if (count == 0) {
        JOptionPane.showMessageDialog(null, "No customer found with room number: " + roomnumber);
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(null, 
        "Are you sure you want to delete this record?", 
        "Confirm", 
        JOptionPane.YES_NO_OPTION);
    
    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    // Perform deletion
    String deleteQuery = "DELETE FROM customer WHERE roomnumber = ?";
    pst = con.prepareStatement(deleteQuery);
    pst.setString(1, roomnumber);
    int affectedRows = pst.executeUpdate();

    if (affectedRows > 0) {
        JOptionPane.showMessageDialog(null, 
            "Successfully deleted " + affectedRows + " record(s).");
        
        // Clear fields
        txtadhar.setText("");
        txtname.setText("");
        txtmobilenumber.setText("");
        txtnat.setText("");
        txtprice.setText("");
        combogender.setSelectedIndex(0);
        comboroomtype.setSelectedIndex(0);
        combobed.setSelectedIndex(0);
        comboroomnumber.setSelectedIndex(0);
        
        // Consider updating room status if needed
        String updateRoomQuery = "UPDATE room SET status = 'NOT-BOOKED' WHERE roomnumber = ?";
        pst = con.prepareStatement(updateRoomQuery);
        pst.setString(1, roomnumber);
        pst.executeUpdate();
        
    } else {
        JOptionPane.showMessageDialog(null, "Delete failed unexpectedly.");
    }

} catch (SQLException e) {
    JOptionPane.showMessageDialog(null, 
        "Database error: " + e.getMessage(), 
        "Error", 
        JOptionPane.ERROR_MESSAGE);
    e.printStackTrace();
} finally {
    try {
        if (pst != null) pst.close();
        if (con != null) con.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}


        
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void combobedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combobedActionPerformed


   
        Abdi(); // markasta oo bed la doorto
    


        // TODO add your handling code here:
    }//GEN-LAST:event_combobedActionPerformed

    private void comboroomtypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboroomtypeActionPerformed


         Abdi();
        
        // TODO add your handling code here:
    }//GEN-LAST:event_comboroomtypeActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed

        this.hide();

        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void txtpriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtpriceActionPerformed

               
        // TODO add your handling code here:
    }//GEN-LAST:event_txtpriceActionPerformed

    private void comboroomnumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboroomnumberActionPerformed


        // TODO add your handling code here:
    }//GEN-LAST:event_comboroomnumberActionPerformed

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
            java.util.logging.Logger.getLogger(Customer_Checkin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Customer_Checkin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Customer_Checkin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Customer_Checkin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    new Customer_Checkin().setVisible(true);
                } catch (SQLException ex) {
                    Logger.getLogger(Customer_Checkin.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }
    
   
    Statement stm;
    public Connection dbconn() {
    Connection conn = null;
    try {
        Class.forName("com.mysql.cj.jdbc.Driver"); // sax driver
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_management", "root", "");
    } catch (Exception e) {
        e.printStackTrace();
    }
    return conn; // ✅ SOO CELI CONNECTION-KA
}

    
   



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Btn_Chech;
    private javax.swing.JButton Btn_clear;
    private javax.swing.JButton Search;
    private javax.swing.JComboBox<String> combobed;
    private javax.swing.JComboBox<String> combogender;
    private javax.swing.JComboBox<String> comboroomnumber;
    private javax.swing.JComboBox<String> comboroomtype;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField txtadhar;
    private javax.swing.JTextField txtdate;
    private javax.swing.JTextField txtmobilenumber;
    private javax.swing.JTextField txtname;
    private javax.swing.JTextField txtnat;
    private javax.swing.JTextField txtprice;
    private javax.swing.JTextField txtsearch;
    // End of variables declaration//GEN-END:variables
}
