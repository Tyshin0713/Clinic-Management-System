package Receptionist;

import java.io.*;
import javax.swing.*;
import java.util.*;


public class Update_appointment extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Update_appointment.class.getName());
    public Update_appointment() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Time_Button = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        Exit_Button = new javax.swing.JButton();
        Date_Button = new javax.swing.JButton();
        ID_to_change = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        Status_Button = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(870, 300));

        Time_Button.setText("Time");
        Time_Button.addActionListener(this::Time_ButtonActionPerformed);

        jLabel1.setText("PLEASE CLICK WHICH ONE TO UPDATE");

        Exit_Button.setText("Exit");
        Exit_Button.addActionListener(this::Exit_ButtonActionPerformed);

        Date_Button.setText("Date");
        Date_Button.addActionListener(this::Date_ButtonActionPerformed);

        ID_to_change.addActionListener(this::ID_to_changeActionPerformed);

        jLabel2.setText("Appointment ID: ");

        Status_Button.setText("Status");
        Status_Button.addActionListener(this::Status_ButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(201, 201, 201)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(ID_to_change, javax.swing.GroupLayout.PREFERRED_SIZE, 379, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(144, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Exit_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Date_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Time_Button, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Status_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(72, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ID_to_change, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(41, 41, 41)
                .addComponent(jLabel1)
                .addGap(40, 40, 40)
                .addComponent(Date_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Time_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Status_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Exit_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(93, 93, 93))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Time_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Time_ButtonActionPerformed

        
        String new_Time=javax.swing.JOptionPane.showInputDialog(this,"Updated Time: ");
        
        
        try{
            File file=new File("Appointment.txt");
            Scanner reader=new Scanner(file);
            StringBuilder updatedContent=new StringBuilder();
            boolean found=false;
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                if(line.equals("Appointment ID: "+ID_to_change.getText())){
                    found=true;
                    updatedContent.append(line).append("\n");
                    
                    String patientRole3=reader.nextLine();
                    updatedContent.append(patientRole3).append("\n");
                    
                    String DoctorRole3=reader.nextLine();
                    updatedContent.append(DoctorRole3).append("\n");
                    
                    String NurseRole3=reader.nextLine();
                    updatedContent.append(NurseRole3).append("\n");
                    
                    String DateRole3=reader.nextLine();
                    updatedContent.append(DateRole3).append("\n");
                    
                    reader.nextLine();
                    
                    updatedContent.append("Time: ").append(new_Time).append("\n");
                    
                }else{
                    updatedContent.append(line).append("\n");
                }
            }
            reader.close();
            
            FileWriter writer=new FileWriter("Appointment.txt");
            writer.write(updatedContent.toString());
            writer.close();
            
            if(found){
                javax.swing.JOptionPane.showMessageDialog(this, "Updated Successfull");
            }else{
                javax.swing.JOptionPane.showMessageDialog(this, "Appointment not found!","ERROR",JOptionPane.ERROR_MESSAGE);
            }
            
        }catch(IOException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Error!");
        }
    }//GEN-LAST:event_Time_ButtonActionPerformed

    private void Exit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Exit_ButtonActionPerformed

        Manage_appointments nextPage=new Manage_appointments();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Exit_ButtonActionPerformed

    private void Date_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Date_ButtonActionPerformed

        String new_Date=javax.swing.JOptionPane.showInputDialog(this,"Updated Date: ");
        
        if(new_Date==null||new_Date.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(this, "This Field Is Required!");
            return;
        }
        
        
        try{
            File file=new File("Appointment.txt");
            Scanner reader=new Scanner(file);
            StringBuilder updatedContent=new StringBuilder();
            boolean found=false;
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                if(line.equals("Appointment ID: "+ID_to_change.getText())){
                    found=true;
                    updatedContent.append(line).append("\n");
                    
                    String patientRole2=reader.nextLine();
                    updatedContent.append(patientRole2).append("\n");
                    
                    String DoctorRole2=reader.nextLine();
                    updatedContent.append(DoctorRole2).append("\n");
                    
                    String NurseRole2=reader.nextLine();
                    updatedContent.append(NurseRole2).append("\n");
                    
                    reader.nextLine();
                    
                    updatedContent.append("Date: ").append(new_Date).append("\n");
                    
                }else{
                    updatedContent.append(line).append("\n");
                }
            }
            reader.close();
            
            FileWriter writer=new FileWriter("Appointment.txt");
            writer.write(updatedContent.toString());
            writer.close();
            
            if(found){
                javax.swing.JOptionPane.showMessageDialog(this, "Updated Successfull");
            }else{
                javax.swing.JOptionPane.showMessageDialog(this, "Appointment not found!","ERROR",JOptionPane.ERROR_MESSAGE);
            }
            
        }catch(IOException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Error!","ERROR",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_Date_ButtonActionPerformed

    private void ID_to_changeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ID_to_changeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ID_to_changeActionPerformed

    private void Status_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Status_ButtonActionPerformed

        String new_Status=javax.swing.JOptionPane.showInputDialog(this,"Updated Status: ");
        
        if(new_Status==null||new_Status.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(this, "This Field Is Required!");
            return;
        }
        
        
        try{
            File file=new File("Appointment.txt");
            Scanner reader=new Scanner(file);
            StringBuilder updatedContent=new StringBuilder();
            boolean found=false;
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                if(line.equals("Appointment ID: "+ID_to_change.getText())){
                    found=true;
                    updatedContent.append(line).append("\n");
                    
                    String patientRole4=reader.nextLine();
                    updatedContent.append(patientRole4).append("\n");
                    
                    String DoctorRole4=reader.nextLine();
                    updatedContent.append(DoctorRole4).append("\n");
                    
                    String NurseRole4=reader.nextLine();
                    updatedContent.append(NurseRole4).append("\n");
                    
                    String DateRole4=reader.nextLine();
                    updatedContent.append(DateRole4).append("\n");
                    
                    String TimeRole4=reader.nextLine();
                    updatedContent.append(TimeRole4).append("\n");
                    
                    reader.nextLine();
                    
                    updatedContent.append("Status: ").append(new_Status).append("\n");
                    
                }else{
                    updatedContent.append(line).append("\n");
                }
            }
            reader.close();
            
            FileWriter writer=new FileWriter("Appointment.txt");
            writer.write(updatedContent.toString());
            writer.close();
            
            if(found){
                javax.swing.JOptionPane.showMessageDialog(this, "Updated Successfull");
            }else{
                javax.swing.JOptionPane.showMessageDialog(this, "Appointment not found!","ERROR",JOptionPane.ERROR_MESSAGE);
            }
            
        }catch(IOException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Error!","ERROR",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_Status_ButtonActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Update_appointment().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Date_Button;
    private javax.swing.JButton Exit_Button;
    private javax.swing.JTextField ID_to_change;
    private javax.swing.JButton Status_Button;
    private javax.swing.JButton Time_Button;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
