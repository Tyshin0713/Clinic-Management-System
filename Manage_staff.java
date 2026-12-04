package Admin;


import java.io.*;
import java.util.*;
import javax.swing.*;

public class Manage_staff extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Manage_staff.class.getName());
    
    public Manage_staff() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        view_staff = new javax.swing.JButton();
        Add_Doctor = new javax.swing.JButton();
        update_staff = new javax.swing.JButton();
        Delete_Button = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(870, 350));

        view_staff.setText("View staff");
        view_staff.addActionListener(this::view_staffActionPerformed);

        Add_Doctor.setText("Add Doctor/Nurse/Receptionist");
        Add_Doctor.addActionListener(this::Add_DoctorActionPerformed);

        update_staff.setText("Update staff");
        update_staff.addActionListener(this::update_staffActionPerformed);

        Delete_Button.setText("Delete Staff");
        Delete_Button.addActionListener(this::Delete_ButtonActionPerformed);

        jButton5.setText("Exit");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(view_staff, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(update_staff, javax.swing.GroupLayout.DEFAULT_SIZE, 547, Short.MAX_VALUE)
                    .addComponent(Delete_Button, javax.swing.GroupLayout.DEFAULT_SIZE, 547, Short.MAX_VALUE)
                    .addComponent(jButton5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 547, Short.MAX_VALUE)
                    .addComponent(Add_Doctor, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 547, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(83, 83, 83)
                .addComponent(Add_Doctor)
                .addGap(29, 29, 29)
                .addComponent(view_staff)
                .addGap(32, 32, 32)
                .addComponent(update_staff)
                .addGap(33, 33, 33)
                .addComponent(Delete_Button)
                .addGap(27, 27, 27)
                .addComponent(jButton5)
                .addContainerGap(88, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Add_DoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_DoctorActionPerformed

        Add_Staff nextPage=new Add_Staff();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Add_DoctorActionPerformed

    private void view_staffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_view_staffActionPerformed

        StringBuilder updatedContent=new StringBuilder();                              //VIEW STAFF
        
        try{
            File file=new File("Staff.txt");
            Scanner reader=new Scanner(file);
            
            while(reader.hasNextLine()){
                String line= reader.nextLine();
                updatedContent.append(line).append("\n");
            }
            
            reader.close();
            
            
            JTextArea area=new JTextArea(updatedContent.toString(),20,40);                         //to scroll
            area.setEditable(false);
            JScrollPane scroll=new JScrollPane(area);
            JOptionPane.showMessageDialog(this,scroll);
            
        }catch(FileNotFoundException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Error");
        }
    }//GEN-LAST:event_view_staffActionPerformed

    private void update_staffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_update_staffActionPerformed

        Update_Staff nextPage=new Update_Staff();
        nextPage.setVisible(true);
        
        dispose();
    }//GEN-LAST:event_update_staffActionPerformed

    private void Delete_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Delete_ButtonActionPerformed
      
        String ID_to_change=JOptionPane.showInputDialog(this,"Enter the staff ID that you would like to delete: ");
        
        try{
            File file=new File("Staff.txt");
            Scanner reader=new Scanner(file);
            
            StringBuilder updatedContent=new StringBuilder();
            StringBuilder deletedContent=new StringBuilder();
            
            boolean found=false;
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                if(line.equals("Staff ID: "+ID_to_change)){
                    found=true;
                    
                    deletedContent.append(line).append("\n");
                    
                    for(int i=0; i<6; i++){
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
            
            FileWriter writer=new FileWriter("Staff.txt");
            writer.write(updatedContent.toString());
            writer.close();
            
            if(found){
                JOptionPane.showMessageDialog(this, "Successfully Deleted Staff "+ID_to_change+"!\n"+deletedContent);
            }else{
                JOptionPane.showMessageDialog(this, "Staff not found");
            }
        }catch(IOException e){
            JOptionPane.showMessageDialog(this, "ERROR!");
        }
    }//GEN-LAST:event_Delete_ButtonActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed

        Main_menu nextPage=new Main_menu();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Manage_staff().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_Doctor;
    private javax.swing.JButton Delete_Button;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton update_staff;
    private javax.swing.JButton view_staff;
    // End of variables declaration//GEN-END:variables
}
