
package library.management.system.Slibrary;
import java.awt.event.KeyEvent;
import java.sql.*;
import java.sql.ResultSet;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class lendbook extends DatabaseFrame
{
    private final Map<Integer, LoanReferences> loanReferences = new HashMap<Integer, LoanReferences>();

    private static class LoanReferences {
        private final int bookId;
        private final int memberId;

        private LoanReferences(int bookId, int memberId) {
            this.bookId = bookId;
            this.memberId = memberId;
        }
    }

    public lendbook() {
        initComponents();
        if (!isDatabaseReady()) {
            dispose();
            return;
        }
        book();
        Issuebook_load();
    }

    
    public class BookItem
    {
        int id;
        String name;
        
        public BookItem(int id,String name)
        {
            this.id = id;
            this.name = name;
        }
        public String toString()
        {
            return name;
        }
    }

    private BookItem bookItem(int id) {
        for (int i = 0; i < txtbook.getItemCount(); i++) {
            BookItem item = (BookItem) txtbook.getItemAt(i);
            if (item.id == id) {
                return item;
            }
        }
        return null;
    }

    private void clearLoanFields() {
        txtid.setText("");
        txtmember.setText("");
        txtbook.setSelectedIndex(-1);
        txtissuedate.setDate(null);
        txtrdate.setDate(null);
        txtid.setEditable(true);
        txtmember.setEditable(true);
        jButton1.setEnabled(true);
        jTable1.clearSelection();
    }
    
    public void book()
    {
        try {
            pst = prepareStatement("select id,bname from book");
            rs= pst.executeQuery();
            txtbook.removeAllItems();
            
            while(rs.next()){
                txtbook.addItem(new BookItem (rs.getInt(1),rs.getString(2)));
            }
        } catch (SQLException ex) {
            showDatabaseError("Could not load books", ex);
        } finally {
            closeSqlResources();
        }
    }
    
    public void Issuebook_load()
    {
    
        try {
            pst= prepareStatement("select l.id as loan_id,m.name,b.bname,l.issuedate,l.returndate,"
                    + "l.bookid as loan_book_id,l.memberid as loan_member_id "
                    + "from lendbook l JOIN member m ON l.memberid = m.id JOIN book b ON l.bookid = b.id");
            rs = pst.executeQuery();
            
            DefaultTableModel d= (DefaultTableModel)jTable1.getModel();
            d.setRowCount(0);
            loanReferences.clear();
            
            while(rs.next()){
                int loanId = rs.getInt("loan_id");
                loanReferences.put(loanId, new LoanReferences(
                        rs.getInt("loan_book_id"),
                        rs.getInt("loan_member_id")));
                Vector v2= new Vector();
                v2.add(loanId);
                v2.add(rs.getString("m.name"));
                v2.add(rs.getString("b.bname"));
                v2.add(rs.getString("l.issuedate"));
                v2.add(rs.getString("l.returndate"));
                d.addRow(v2);
            }
            
        } catch (SQLException ex) {
            showDatabaseError("Could not load lending records", ex);
        } finally {
            closeSqlResources();
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtid = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtbook = new javax.swing.JComboBox();
        txtmember = new javax.swing.JTextField();
        txtissuedate = new com.toedter.calendar.JDateChooser();
        txtrdate = new com.toedter.calendar.JDateChooser();
        jPanel3 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jButton61 = new javax.swing.JButton();
        jButton62 = new javax.swing.JButton();
        jButton63 = new javax.swing.JButton();
        jButton64 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(51, 0, 51));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 204, 255));
        jLabel2.setText("Member id");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 204, 255));
        jLabel3.setText("Book");

        txtid.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtidKeyPressed(evt);
            }
        });

        jButton1.setText("Add");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setText("Cancel");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Member Name", "Book", "Date", "Return Date"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class,
                java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 204, 255));
        jLabel4.setText("Return Date");

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 204, 255));
        jLabel5.setText("Member name");

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 204, 255));
        jLabel6.setText("Date");

        txtbook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtbookActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel5))
                        .addGap(31, 31, 31)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtid, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                            .addComponent(txtmember))
                        .addGap(36, 36, 36)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtbook, 0, 131, Short.MAX_VALUE)
                            .addComponent(txtissuedate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtrdate, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(txtbook, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addGap(34, 34, 34)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel5)
                                .addComponent(jLabel6)
                                .addComponent(txtmember, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtissuedate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(txtrdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(52, 52, 52)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel3.setBackground(new java.awt.Color(51, 0, 51));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 25)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 204, 255));
        jLabel9.setText("Library Management System");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(248, 248, 248)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 364, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel9.setBackground(new java.awt.Color(51, 0, 51));
        jPanel9.setForeground(new java.awt.Color(255, 255, 0));
        jPanel9.setFont(new java.awt.Font("Times New Roman", 1, 30)); // NOI18N

        jButton61.setText("Category");
        jButton61.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton61ActionPerformed(evt);
            }
        });

        jButton62.setText("Author");
        jButton62.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton62ActionPerformed(evt);
            }
        });

        jButton63.setText("publisher");
        jButton63.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton63ActionPerformed(evt);
            }
        });

        jButton64.setText("Book");
        jButton64.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton64ActionPerformed(evt);
            }
        });

        jButton5.setText("Member");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(255, 204, 255));
        jButton6.setText("Issue Book");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton7.setText("Return Book");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(204, 204, 204));
        jButton8.setText("Exit");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton61, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton62, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton63, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton64, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton61, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton62, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton63, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton64, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       Integer memberId = positiveInt(txtid.getText(), "Member ID");
       BookItem bitem = (BookItem) txtbook.getSelectedItem();
       java.util.Date issueDate = txtissuedate.getDate();
       java.util.Date returnDate = txtrdate.getDate();
       if (memberId == null) {
           return;
       }
       if (bitem == null) {
           showValidationError("Select a book.");
           return;
       }
       if (issueDate == null || returnDate == null) {
           showValidationError("Select both issue and return dates.");
           return;
       }
       java.time.LocalDate issueDay = new java.sql.Date(issueDate.getTime()).toLocalDate();
       java.time.LocalDate returnDay = new java.sql.Date(returnDate.getTime()).toLocalDate();
       if (returnDay.isBefore(issueDay)) {
           showValidationError("The return date cannot be earlier than the issue date.");
           return;
       }

       boolean originalAutoCommit = true;
       boolean transactionStarted = false;
        try {
            originalAutoCommit = con.getAutoCommit();
            con.setAutoCommit(false);
            transactionStarted = true;

            pst = prepareStatement("select id from member where id=? for update");
            pst.setInt(1, memberId);
            rs = pst.executeQuery();
            if (!rs.next()) {
                closeSqlResources();
                con.rollback();
                showValidationError("The selected member ID does not exist.");
                return;
            }
            closeSqlResources();

            pst = prepareStatement("select id from book where id=? for update");
            pst.setInt(1, bitem.id);
            rs = pst.executeQuery();
            if (!rs.next()) {
                closeSqlResources();
                con.rollback();
                showValidationError("The selected book no longer exists.");
                return;
            }
            closeSqlResources();

            pst = prepareStatement("select id from lendbook where memberid=? and bookid=? for update");
            pst.setInt(1, memberId);
            pst.setInt(2, bitem.id);
            rs = pst.executeQuery();
            if (rs.next()) {
                closeSqlResources();
                con.rollback();
                showValidationError("This member already has an active loan for this book.");
                return;
            }
            closeSqlResources();

            pst = prepareStatement("insert into lendbook(memberid,bookid,issuedate,returndate) values(?,?,?,?)");
            pst.setInt(1, memberId);
            pst.setInt(2, bitem.id);
            pst.setDate(3, new java.sql.Date(issueDate.getTime()));
            pst.setDate(4, new java.sql.Date(returnDate.getTime()));
            if (pst.executeUpdate() != 1) {
                throw new SQLException("The lending record was not created.");
            }
            closeSqlResources();
            con.commit();

            showInfo("Book issued");
            clearLoanFields();
            Issuebook_load();
        } catch (SQLException ex) {
            if (transactionStarted) {
                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    ex.addSuppressed(rollbackError);
                }
            }
            showDatabaseError("Could not issue book", ex);
        } finally {
            closeSqlResources();
            if (transactionStarted) {
                try {
                    con.setAutoCommit(originalAutoCommit);
                } catch (SQLException ex) {
                    showDatabaseError("Could not restore database transaction settings", ex);
                }
            }
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
     
       int selectedRow = selectedModelRow(jTable1);
       if (selectedRow < 0) {
           return;
       }
       DefaultTableModel d1= (DefaultTableModel)jTable1.getModel();
       int id = Integer.parseInt(d1.getValueAt(selectedRow, 0).toString());
       LoanReferences references = loanReferences.get(id);
       if (references == null) {
           showInfo("Could not load the selected loan. Refresh the table and try again.");
           return;
       }
       int memberId = references.memberId;
       BookItem bitem = (BookItem) txtbook.getSelectedItem();
       java.util.Date issueDate = txtissuedate.getDate();
       java.util.Date returnDate = txtrdate.getDate();
       if (bitem == null) {
           showValidationError("Select a book.");
           return;
       }
       if (issueDate == null || returnDate == null) {
           showValidationError("Select both issue and return dates.");
           return;
       }
       java.time.LocalDate issueDay = new java.sql.Date(issueDate.getTime()).toLocalDate();
       java.time.LocalDate returnDay = new java.sql.Date(returnDate.getTime()).toLocalDate();
       if (returnDay.isBefore(issueDay)) {
           showValidationError("The return date cannot be earlier than the issue date.");
           return;
       }

       boolean originalAutoCommit = true;
       boolean transactionStarted = false;
        try {
            originalAutoCommit = con.getAutoCommit();
            con.setAutoCommit(false);
            transactionStarted = true;

            pst = prepareStatement("select id from member where id=? for update");
            pst.setInt(1, memberId);
            rs = pst.executeQuery();
            if (!rs.next()) {
                closeSqlResources();
                con.rollback();
                showValidationError("The member for this loan no longer exists.");
                return;
            }
            closeSqlResources();

            pst = prepareStatement("select id from book where id=? for update");
            pst.setInt(1, bitem.id);
            rs = pst.executeQuery();
            if (!rs.next()) {
                closeSqlResources();
                con.rollback();
                showValidationError("The selected book no longer exists.");
                return;
            }
            closeSqlResources();

            pst = prepareStatement("select id from lendbook "
                    + "where memberid=? and bookid=? and id<>? for update");
            pst.setInt(1, memberId);
            pst.setInt(2, bitem.id);
            pst.setInt(3, id);
            rs = pst.executeQuery();
            if (rs.next()) {
                closeSqlResources();
                con.rollback();
                showValidationError("This member already has an active loan for this book.");
                return;
            }
            closeSqlResources();

            pst = prepareStatement("update lendbook set bookid=?,issuedate=?,returndate=? "
                    + "where id=? and memberid=?");
            pst.setInt(1, bitem.id);
            pst.setDate(2, new java.sql.Date(issueDate.getTime()));
            pst.setDate(3, new java.sql.Date(returnDate.getTime()));
            pst.setInt(4, id);
            pst.setInt(5, memberId);
            if (pst.executeUpdate() != 1) {
                throw new SQLException("The lending record was not updated.");
            }
            closeSqlResources();
            con.commit();

            showInfo("Lending record updated");
            clearLoanFields();
            Issuebook_load();
        } catch (SQLException ex) {
            if (transactionStarted) {
                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    ex.addSuppressed(rollbackError);
                }
            }
            showDatabaseError("Could not update lending record", ex);
        } finally {
            closeSqlResources();
            if (transactionStarted) {
                try {
                    con.setAutoCommit(originalAutoCommit);
                } catch (SQLException ex) {
                    showDatabaseError("Could not restore database transaction settings", ex);
                }
            }
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
    
    int selectIndex = jTable1.getSelectedRow();
    if (selectIndex < 0) {
        return;
    }
    int modelRow = jTable1.convertRowIndexToModel(selectIndex);
    DefaultTableModel d1= (DefaultTableModel)jTable1.getModel();
         int loanId = Integer.parseInt(d1.getValueAt(modelRow, 0).toString());
         LoanReferences references = loanReferences.get(loanId);
         if (references == null) {
             showInfo("Could not load the selected loan. Refresh the table and try again.");
             return;
         }
         txtid.setText(String.valueOf(references.memberId));
         txtbook.setSelectedItem(bookItem(references.bookId));
        txtmember.setText(d1.getValueAt(modelRow, 1).toString());
        
        try {
            java.util.Date date = new SimpleDateFormat("yyyy-MM-dd").parse(d1.getValueAt(modelRow, 3).toString());
            txtissuedate.setDate(date);
            
            java.util.Date date2 = new SimpleDateFormat("yyyy-MM-dd").parse(d1.getValueAt(modelRow, 4).toString());
            txtrdate.setDate(date2);
        } catch (ParseException ex) {
            showValidationError("Could not read the selected loan dates.");
        }
        txtid.setEditable(false);
        txtmember.setEditable(false);
         jButton1.setEnabled(false);
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        int selectedRow = selectedModelRow(jTable1);
        if (selectedRow < 0) {
            return;
        }
        DefaultTableModel d1= (DefaultTableModel)jTable1.getModel();
        int id = Integer.parseInt(d1.getValueAt(selectedRow, 0).toString());
        
    
        try {
            pst=prepareStatement("delete from lendbook where id=? ");
            pst.setInt(1, id);
            int k=pst.executeUpdate();
            
            if(k==1)
            {
            showInfo("Lending record deleted");
           
           clearLoanFields();
           Issuebook_load();
            }
            else
            {
                showInfo("Lending record was not deleted.");
           
             }
        } catch (SQLException ex) {
            showDatabaseError("Could not delete lending record", ex);
        } finally {
            closeSqlResources();
        } 
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        Main m=new Main();
        this.setVisible(false);
            m.setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton61ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton61ActionPerformed
        // TODO add your handling code here:
        Category c=new Category();
         this.setVisible(false);
        c.setVisible(true);
    }//GEN-LAST:event_jButton61ActionPerformed

    private void jButton62ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton62ActionPerformed

        Author a= new Author();
         this.setVisible(false);
        a.setVisible(true);
    }//GEN-LAST:event_jButton62ActionPerformed

    private void jButton63ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton63ActionPerformed
        // TODO add your handling code here:
        Publisher p=new Publisher();
         this.setVisible(false);
        p.setVisible(true);
    }//GEN-LAST:event_jButton63ActionPerformed

    private void jButton64ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton64ActionPerformed
        // TODO add your handling code here:
         Book b= new Book();
          this.setVisible(false);
        b.setVisible(true);
    }//GEN-LAST:event_jButton64ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        Member m = new Member();
         this.setVisible(false);
        m.setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
        Returnbook r= new Returnbook();
         this.setVisible(false);
        r.setVisible(true);
    }//GEN-LAST:event_jButton7ActionPerformed

    private void txtidKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtidKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode() == KeyEvent.VK_ENTER)
        {
            Integer memberId = positiveInt(txtid.getText(), "Member ID");
            if (memberId == null) {
                txtmember.setText("");
                return;
            }
            txtmember.setText("");
            try {
                pst = prepareStatement("select id,name from member where id = ?");
                pst.setInt(1, memberId);
                rs = pst.executeQuery();
                
                if(rs.next()==false)
                {
                    showInfo("Member ID not found.");
                }
                else
                {
                    String membername = rs.getString("name");
                   txtmember.setText(membername.trim());
                }
                
            } catch (SQLException ex) {
                showDatabaseError("Could not look up member", ex);
            } finally {
                closeSqlResources();
            }
        }
    }//GEN-LAST:event_txtidKeyPressed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        clearLoanFields();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jButton8ActionPerformed

    private void txtbookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtbookActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtbookActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton61;
    private javax.swing.JButton jButton62;
    private javax.swing.JButton jButton63;
    private javax.swing.JButton jButton64;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JComboBox txtbook;
    private javax.swing.JTextField txtid;
    private com.toedter.calendar.JDateChooser txtissuedate;
    private javax.swing.JTextField txtmember;
    private com.toedter.calendar.JDateChooser txtrdate;
    // End of variables declaration//GEN-END:variables

    

    

    
}
