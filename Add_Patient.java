package Receptionist;


import java.io.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class Add_Patient extends javax.swing.JFrame {
    
    private DefaultTableModel model=new DefaultTableModel();
    private String[] columnName={"Patient ID","Name","Age","Gender","Phone Number"};
    private int row=-1;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Add_Patient.class.getName());
    public Add_Patient() {
        model.setColumnIdentifiers(columnName);
        initComponents();
        LoopDataIntoTable("Patient.txt");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        Number_TextField = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        Add_Button = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        Delete_Button = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        Edit_Button = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        Patient_ID_TextField = new javax.swing.JTextField();
        Age_TextField = new javax.swing.JTextField();
        Gender_TextField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        Staff_Table = new javax.swing.JTable();
        Name_TextField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Patient ID");

        jLabel2.setText("Name");

        Add_Button.setText("Add");
        Add_Button.addActionListener(this::Add_ButtonActionPerformed);

        jLabel3.setText("Age");

        Delete_Button.setText("Delete");
        Delete_Button.addActionListener(this::Delete_ButtonActionPerformed);

        jLabel4.setText("Gender");

        Edit_Button.setText("Exit");
        Edit_Button.addActionListener(this::Edit_ButtonActionPerformed);

        jLabel5.setText("Phone Number");

        Patient_ID_TextField.addActionListener(this::Patient_ID_TextFieldActionPerformed);

        Staff_Table.setModel(model);
        Staff_Table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Staff_TableMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(Staff_Table);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addComponent(jLabel5)
                        .addGap(18, 18, 18)
                        .addComponent(Number_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(94, 94, 94)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(18, 18, 18)
                                .addComponent(Gender_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(18, 18, 18)
                                .addComponent(Name_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(Age_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(Add_Button, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(Delete_Button, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(Edit_Button, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(18, 18, 18)
                                .addComponent(Patient_ID_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 591, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(93, 93, 93)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(Patient_ID_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Name_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Age_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Gender_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(Number_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(Add_Button)
                .addGap(18, 18, 18)
                .addComponent(Delete_Button)
                .addGap(18, 18, 18)
                .addComponent(Edit_Button)
                .addContainerGap(87, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    public void clearTextField(){
        Patient_ID_TextField.setText("");
        Name_TextField.setText("");
        Age_TextField.setText("");
        Gender_TextField.setText("");
        Number_TextField.setText("");
    }
    
    public void LoopDataIntoTable(String filename){
    try{
        FileReader fr = new FileReader(filename);
        BufferedReader br = new BufferedReader(fr);

        String line;
        String[] data = new String[5];

        while((line = br.readLine()) != null){
            if(line.startsWith("Patient ID:")){
                data[0] = line.substring(11).trim();
            }else if(line.startsWith("Name:")){
                data[1] = line.substring(5).trim();
            }else if(line.startsWith("Age:")){
                data[2] = line.substring(4).trim();
            }else if(line.startsWith("Gender:")){
                data[3] = line.substring(7).trim();
            }else if(line.startsWith("Phone Number:")){
                data[4] = line.substring(13).trim();
            }

            if(line.trim().equals("-------------------------")){
                
                model.addRow(data);
                data = new String[5];
            }
        }
        
        br.close();
        fr.close();
        
    }catch(IOException e){
        JOptionPane.showMessageDialog(this,"Error!");
    }
}
    private void Add_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_ButtonActionPerformed

        String id=Patient_ID_TextField.getText();
        String name=Name_TextField.getText();
        String age=Age_TextField.getText();
        String gender=Gender_TextField.getText();
        String number=Number_TextField.getText();
        


        if(id.isEmpty()|| name.isEmpty()|| age.isEmpty()|| gender.isEmpty()|| number.isEmpty()){

            JOptionPane.showMessageDialog(this,"All fields are required!");
            return;
        }
        
        if(!age.matches("\\d+")){
            JOptionPane.showMessageDialog(null,"Age must contain numbers only!");
            return;
        }
        
        if(!number.matches("\\d+")){
            JOptionPane.showMessageDialog(null,"Phone number must contain numbers only!");
            return;
        }
        
        String newRow[]={id,name,age,gender,number};

        model.addRow(newRow);


        clearTextField();

        try{
            FileWriter writer=new FileWriter("Patient.txt",true);

            writer.write("Patient ID: "+id+"\n");
            writer.write("Name: "+name+"\n");
            writer.write("Age: "+age+"\n");
            writer.write("Gender: "+gender+"\n");
            writer.write("Phone Number: "+number+"\n");
            writer.write("-------------------------\n");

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
                String targetID=Patient_ID_TextField.getText();
                model.removeRow(row);
                row=-1;
                clearTextField();
                try{
                    File file=new File("Patient.txt");
                    Scanner reader=new Scanner(file);

                    StringBuilder updatedContent=new StringBuilder();
                    StringBuilder deletedContent=new StringBuilder();

                    boolean found=false;

                    while(reader.hasNextLine()){
                        String line=reader.nextLine();

                        if(line.equals("Patient ID: "+targetID)){
                            found=true;

                            deletedContent.append(line).append("\n");

                            for(int i=0; i<5; i++){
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

                    FileWriter writer=new FileWriter("Patient.txt");
                    writer.write(updatedContent.toString());
                    writer.close();

                    if(found){
                        JOptionPane.showMessageDialog(this, "Successfully Deleted Patient "+targetID+"!\n"+deletedContent);
                    }else{
                        JOptionPane.showMessageDialog(this, "Patient not found");
                    }
                }catch(IOException e){
                    JOptionPane.showMessageDialog(this, "ERROR!");
                }
            }
        }
    }//GEN-LAST:event_Delete_ButtonActionPerformed

    private void Edit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Edit_ButtonActionPerformed

        Manage_patients nextPage=new Manage_patients();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Edit_ButtonActionPerformed

    private void Staff_TableMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Staff_TableMouseReleased

        row=Staff_Table.getSelectedRow();

        String id=String.valueOf(model.getValueAt(row,0));
        String name=String.valueOf(model.getValueAt(row,1));
        String age=String.valueOf(model.getValueAt(row,2));
        String gender=String.valueOf(model.getValueAt(row,3));
        String number=String.valueOf(model.getValueAt(row,4));

        Patient_ID_TextField.setText(id);
        Name_TextField.setText(name);
        Age_TextField.setText(age);
        Gender_TextField.setText(gender);
        Number_TextField.setText(number);

    }//GEN-LAST:event_Staff_TableMouseReleased

    private void Patient_ID_TextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Patient_ID_TextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Patient_ID_TextFieldActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Add_Patient().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_Button;
    private javax.swing.JTextField Age_TextField;
    private javax.swing.JButton Delete_Button;
    private javax.swing.JButton Edit_Button;
    private javax.swing.JTextField Gender_TextField;
    private javax.swing.JTextField Name_TextField;
    private javax.swing.JTextField Number_TextField;
    private javax.swing.JTextField Patient_ID_TextField;
    private javax.swing.JTable Staff_Table;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
