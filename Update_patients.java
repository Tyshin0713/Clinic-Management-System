package Receptionist;

import java.io.*;
import java.util.*;
import javax.swing.*;


public class Update_patients extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Update_patients.class.getName());

    public Update_patients() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        Num_button = new javax.swing.JButton();
        Age_button = new javax.swing.JButton();
        ID_to_change = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        Exit_Button = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(870, 300));

        jLabel1.setText("PLEASE CLICK WHICH ONE TO UPDATE");

        Num_button.setText("Phone Number");
        Num_button.addActionListener(this::Num_buttonActionPerformed);

        Age_button.setText("Age");
        Age_button.addActionListener(this::Age_buttonActionPerformed);

        ID_to_change.addActionListener(this::ID_to_changeActionPerformed);

        jLabel2.setText("Patient ID:");

        Exit_Button.setText("Exit");
        Exit_Button.addActionListener(this::Exit_ButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(220, 220, 220)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(ID_to_change, javax.swing.GroupLayout.PREFERRED_SIZE, 379, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 268, Short.MAX_VALUE))
                    .addComponent(Num_button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Age_button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Exit_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(76, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ID_to_change, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(41, 41, 41)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(Age_button, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Num_button, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Exit_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Num_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Num_buttonActionPerformed

        String new_num=javax.swing.JOptionPane.showInputDialog(this,"Enter the updated phone number: ");
        if(new_num==null||new_num.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(this, "This Field Is Required!");
            return;
        }
        
        
        try{
            File file=new File("Patient.txt");
            Scanner reader=new Scanner(file);
            StringBuilder updatedContent=new StringBuilder();
            
            boolean found=false;
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                if(line.equals("Patient ID: "+ID_to_change.getText())){
                    found=true;
                    
                    updatedContent.append(line).append("\n");
                    
                    String nameRole1=reader.nextLine();
                    updatedContent.append(nameRole1).append("\n");
                    
                    String ageRole1=reader.nextLine();
                    updatedContent.append(ageRole1).append("\n");
                    
                    String genderRole1=reader.nextLine();
                    updatedContent.append(genderRole1).append("\n");
                    
                    reader.nextLine();
                    
                    updatedContent.append("Phone Number: ").append(new_num).append("\n");
                    
                    
                }else{
                    updatedContent.append(line).append("\n");
                }
            }
            reader.close();
            
            FileWriter writer=new FileWriter("Patient.txt");
            writer.write(updatedContent.toString());
            writer.close();
            
            if (found){
                javax.swing.JOptionPane.showMessageDialog(this, "Updated Successfully!");
            }else{
                javax.swing.JOptionPane.showMessageDialog(this, "Patient not found","ERROR",JOptionPane.ERROR_MESSAGE);
            }
        }catch(IOException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Error!","ERROR",JOptionPane.ERROR_MESSAGE);
        }
        
    }//GEN-LAST:event_Num_buttonActionPerformed

    private void Age_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Age_buttonActionPerformed

        String Age_to_change=javax.swing.JOptionPane.showInputDialog(this,"Enter the updated age: ");
        
        if(Age_to_change==null||Age_to_change.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(this, "This Field Is Required!");
            return;
        }
        
        
        try{
            File file=new File("Patient.txt");
            Scanner reader=new Scanner(file);
            StringBuilder updatedContent=new StringBuilder();
            boolean found=false;
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                if(line.equals("Patient ID: "+ID_to_change.getText())){
                    found=true;
                    updatedContent.append(line).append("\n");
                    
                    String nameRole=reader.nextLine();
                    updatedContent.append(nameRole).append("\n");
                    
                    reader.nextLine();
                    
                    updatedContent.append("Age: ").append(Age_to_change).append("\n");
                }else{
                    updatedContent.append(line).append("\n");
                }
            }
            reader.close();
            
            FileWriter writer=new FileWriter("Patient.txt");
            writer.write(updatedContent.toString());
            writer.close();
            
            if(found){
                javax.swing.JOptionPane.showMessageDialog(this, "Updated Successfully!");
            }else{
                javax.swing.JOptionPane.showMessageDialog(this, "Patient not found","ERROR",JOptionPane.ERROR_MESSAGE);
            }
        }catch(IOException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Error!","ERROR",JOptionPane.ERROR_MESSAGE);
        }
        
    }//GEN-LAST:event_Age_buttonActionPerformed

    private void ID_to_changeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ID_to_changeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ID_to_changeActionPerformed

    private void Exit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Exit_ButtonActionPerformed

        Manage_patients nextPage=new Manage_patients();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Exit_ButtonActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Update_patients().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Age_button;
    private javax.swing.JButton Exit_Button;
    private javax.swing.JTextField ID_to_change;
    private javax.swing.JButton Num_button;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
