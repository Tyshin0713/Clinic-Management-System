package Receptionist;

import java.io.*;
import javax.swing.*;
import java.util.*;


public class Assign_Doctor_Nurse extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Assign_Doctor_Nurse.class.getName());
    public Assign_Doctor_Nurse() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Assign_Nurse_Button = new javax.swing.JButton();
        Exit_Button = new javax.swing.JButton();
        Assign_Doctor_Button = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        Appointment_ID = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Assign_Nurse_Button.setText("Assign Nurse");
        Assign_Nurse_Button.addActionListener(this::Assign_Nurse_ButtonActionPerformed);

        Exit_Button.setText("Exit");
        Exit_Button.addActionListener(this::Exit_ButtonActionPerformed);

        Assign_Doctor_Button.setText("Assign Doctor");
        Assign_Doctor_Button.addActionListener(this::Assign_Doctor_ButtonActionPerformed);

        jLabel1.setText("Appointment ID:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(Exit_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Assign_Doctor_Button, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 629, Short.MAX_VALUE)
                    .addComponent(Assign_Nurse_Button, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(Appointment_ID, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(Appointment_ID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 69, Short.MAX_VALUE)
                .addComponent(Assign_Doctor_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Assign_Nurse_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Exit_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Assign_Doctor_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Assign_Doctor_ButtonActionPerformed

        String Doctor_ID=javax.swing.JOptionPane.showInputDialog(this,"Doctor ID: ");
        
        if(Doctor_ID==null||Doctor_ID.isEmpty()){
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
                
                if(line.equals("Appointment ID: "+Appointment_ID.getText())){
                    found=true;
                    updatedContent.append(line).append("\n");
                    
                    String patientRole=reader.nextLine();
                    updatedContent.append(patientRole).append("\n");
                    
                    reader.nextLine();
                    
                    updatedContent.append("Doctor ID: ").append(Doctor_ID).append("\n");
                }else{
                    updatedContent.append(line).append("\n");
                }
            }
            reader.close();
            
            FileWriter writer=new FileWriter("Appointment.txt");
            writer.write(updatedContent.toString());
            writer.close();
            
            if(found){
                javax.swing.JOptionPane.showMessageDialog(this,"Successfully updated!");
            }else{
                javax.swing.JOptionPane.showMessageDialog(this,"Appointment Not Found!");
            }
        }catch(IOException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Error Updating File");
        }
    }//GEN-LAST:event_Assign_Doctor_ButtonActionPerformed

    private void Assign_Nurse_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Assign_Nurse_ButtonActionPerformed

        
        String Nurse_ID=javax.swing.JOptionPane.showInputDialog(this,"Nurse ID: ");
        
        if(Nurse_ID==null||Nurse_ID.isEmpty()){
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
                
                if(line.equals("Appointment ID: "+Appointment_ID.getText())){
                    found=true;
                    updatedContent.append(line).append("\n");
                    
                    String patientRole=reader.nextLine();
                    updatedContent.append(patientRole).append("\n");
                    
                    String doctorRole=reader.nextLine();
                    updatedContent.append(doctorRole).append("\n");
                    
                    reader.nextLine();
                    
                    updatedContent.append("Nurse ID: ").append(Nurse_ID).append("\n");
                }else{
                    updatedContent.append(line).append("\n");
                }
            }
            reader.close();
            
            FileWriter writer=new FileWriter("Appointment.txt");
            writer.write(updatedContent.toString());
            writer.close();
            
            if(found){
                javax.swing.JOptionPane.showMessageDialog(this,"Successfully updated!");
            }else{
                javax.swing.JOptionPane.showMessageDialog(this,"Appointment Not Found!");
            }
        }catch(IOException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Error Updating File");
        }
    }//GEN-LAST:event_Assign_Nurse_ButtonActionPerformed

    private void Exit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Exit_ButtonActionPerformed

        Main_menu nextPage=new Main_menu();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Exit_ButtonActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new Assign_Doctor_Nurse().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Appointment_ID;
    private javax.swing.JButton Assign_Doctor_Button;
    private javax.swing.JButton Assign_Nurse_Button;
    private javax.swing.JButton Exit_Button;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
