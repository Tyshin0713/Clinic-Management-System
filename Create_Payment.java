package Receptionist;


import java.io.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class Create_Payment extends javax.swing.JFrame {
    private DefaultTableModel model=new DefaultTableModel();
    private String[] columnName={"Payment ID","Patient ID","Amount","Date"};
    private int row=-1;
   
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Create_Payment.class.getName());
    public Create_Payment() {
        model.setColumnIdentifiers(columnName);
        initComponents();
        LoopDataIntoTable("Receipt.txt");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Date = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        Staff_Table = new javax.swing.JTable();
        Patient_ID = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Add_Button = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        Delete_Button = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        Edit_Button = new javax.swing.JButton();
        ID = new javax.swing.JTextField();
        Amount = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Staff_Table.setModel(model);
        Staff_Table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Staff_TableMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(Staff_Table);

        jLabel1.setText("Payment ID");

        jLabel2.setText("Patient ID");

        Add_Button.setText("Add");
        Add_Button.addActionListener(this::Add_ButtonActionPerformed);

        jLabel3.setText("Amount");

        Delete_Button.setText("Delete");
        Delete_Button.addActionListener(this::Delete_ButtonActionPerformed);

        jLabel4.setText("Date");

        Edit_Button.setText("Exit");
        Edit_Button.addActionListener(this::Edit_ButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(50, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Add_Button, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(Delete_Button, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(Edit_Button, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(Date, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(ID, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Patient_ID, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Amount, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 591, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 453, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(112, 112, 112)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(ID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Patient_ID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Amount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Date, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Add_Button)
                .addGap(18, 18, 18)
                .addComponent(Delete_Button)
                .addGap(18, 18, 18)
                .addComponent(Edit_Button)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Staff_TableMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Staff_TableMouseReleased

        row=Staff_Table.getSelectedRow();

        String id=String.valueOf(model.getValueAt(row,0));
        String patientID=String.valueOf(model.getValueAt(row,1));
        String amount=String.valueOf(model.getValueAt(row,2));
        String date=String.valueOf(model.getValueAt(row,3));

        ID.setText(id);
        Patient_ID.setText(patientID);
        Amount.setText(amount);
        Date.setText(date);

    }//GEN-LAST:event_Staff_TableMouseReleased
    public void clearTextField(){
        ID.setText("");
        Patient_ID.setText("");
        Amount.setText("");
        Date.setText("");
    }
    
    public void LoopDataIntoTable(String filename){
    try{
        FileReader fr = new FileReader(filename);
        BufferedReader br = new BufferedReader(fr);

        String line;
        String[] data = new String[4];

        while((line = br.readLine()) != null){
            if(line.startsWith("Payment ID:")){
                data[0] = line.substring(11).trim();
                
            }else if(line.startsWith("Patient ID:")){
                data[1] = line.substring(11).trim();
                
            }else if(line.startsWith("Amount:")){
                data[2] = line.substring(7).trim();
                
            }else if(line.startsWith("Date:")){
                data[3] = line.substring(5).trim();
                
            }
            
            if(line.trim().equals("---------------------------")){

                model.addRow(data);
                data = new String[4];
            }
        }

        br.close();
        fr.close();

    }catch(IOException e){
        JOptionPane.showMessageDialog(this,"Error!");
    }
}
    private void Add_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_ButtonActionPerformed

        String id=ID.getText();
        String patientID=Patient_ID.getText();
        String amount=Amount.getText();
        String date=Date.getText();


        if(id.isEmpty()|| patientID.isEmpty()|| amount.isEmpty()|| date.isEmpty()){

            JOptionPane.showMessageDialog(null,"All fields are required!");
            return;
        }
        
        if(!amount.contains("RM")){
            JOptionPane.showMessageDialog(null,"Receipt amount must contain \"RM\" infront!");
            return;            
        }

        String newRow[]={id,patientID,amount,date};

        model.addRow(newRow);

        clearTextField();

        try{
            FileWriter writer=new FileWriter("Receipt.txt",true);

            writer.write("Appointment ID: "+id+"\n");
            writer.write("Patient ID: "+patientID+"\n");
            writer.write("Amount: "+amount+"\n");
            writer.write("Date: "+date+"\n");
            writer.write("---------------------------\n");

            writer.close();

            JOptionPane.showMessageDialog(this,"Updated Successfully!");

        }catch(IOException e){
            JOptionPane.showMessageDialog(this,"Error!");
        }
    }//GEN-LAST:event_Add_ButtonActionPerformed

    private void Delete_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Delete_ButtonActionPerformed

        if(row==-1){
            JOptionPane.showMessageDialog(this,"Please selct one row");

        }else{
            int option=JOptionPane.showConfirmDialog(this,"Are you sure you want to delete?");
            if(option==0){
                String targetID=ID.getText();
                model.removeRow(row);
                row=-1;
                clearTextField();
                try{
                    File file=new File("Receipt.txt");
                    Scanner reader=new Scanner(file);

                    StringBuilder updatedContent=new StringBuilder();
                    StringBuilder deletedContent=new StringBuilder();

                    boolean found=false;

                    while(reader.hasNextLine()){
                        String line=reader.nextLine();

                        if(line.equals("Appointment ID: "+targetID)){
                            found=true;

                            deletedContent.append(line).append("\n");

                            for(int i=1; i<5; i++){
                                if(reader.hasNextLine()){
                                    String deleted_info=reader.nextLine();
                                    deletedContent.append(deleted_info).append("\n");
                                }
                            }

                        }else{
                            updatedContent.append(line).append("\n");
                        }
                    }
                    reader.close();

                    FileWriter writer=new FileWriter("Receipt.txt");
                    writer.write(updatedContent.toString());
                    writer.close();

                    if(found){
                        JOptionPane.showMessageDialog(this, "Successfully Deleted Staff "+targetID+"!\n"+deletedContent);
                    }else{
                        JOptionPane.showMessageDialog(this, "Staff not found");
                    }
                }catch(IOException e){
                    JOptionPane.showMessageDialog(this, "ERROR!");
                }
            }
        }
    }//GEN-LAST:event_Delete_ButtonActionPerformed

    private void Edit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Edit_ButtonActionPerformed

        Payment_Receipt nextPage=new Payment_Receipt();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Edit_ButtonActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Create_Payment().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_Button;
    private javax.swing.JTextField Amount;
    private javax.swing.JTextField Date;
    private javax.swing.JButton Delete_Button;
    private javax.swing.JButton Edit_Button;
    private javax.swing.JTextField ID;
    private javax.swing.JTextField Patient_ID;
    private javax.swing.JTable Staff_Table;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
