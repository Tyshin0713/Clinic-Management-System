package Admin;

import java.io.*;
import java.util.*;
import javax.swing.*;


public class View_Dashboard extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(View_Dashboard.class.getName());
    public View_Dashboard() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Total_Appointments_Button = new javax.swing.JButton();
        Total_Staff_Button = new javax.swing.JButton();
        Exit_Button = new javax.swing.JButton();
        Total_Patient_Button = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Total_Appointments_Button.setText("Total Appointments");
        Total_Appointments_Button.addActionListener(this::Total_Appointments_ButtonActionPerformed);

        Total_Staff_Button.setText("Total Staff");
        Total_Staff_Button.addActionListener(this::Total_Staff_ButtonActionPerformed);

        Exit_Button.setText("Exit");
        Exit_Button.addActionListener(this::Exit_ButtonActionPerformed);

        Total_Patient_Button.setText("Total Patients");
        Total_Patient_Button.addActionListener(this::Total_Patient_ButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Total_Appointments_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Total_Staff_Button, javax.swing.GroupLayout.DEFAULT_SIZE, 591, Short.MAX_VALUE)
                    .addComponent(Exit_Button, javax.swing.GroupLayout.DEFAULT_SIZE, 591, Short.MAX_VALUE)
                    .addComponent(Total_Patient_Button, javax.swing.GroupLayout.DEFAULT_SIZE, 591, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(109, Short.MAX_VALUE)
                .addComponent(Total_Patient_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Total_Appointments_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Total_Staff_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Exit_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(85, 85, 85))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Total_Patient_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Total_Patient_ButtonActionPerformed

        
        StringBuilder updatedContent=new StringBuilder();                              
        
        try{
            File file=new File("Patient.txt");
            Scanner reader=new Scanner(file);
            
            while(reader.hasNextLine()){
                String line= reader.nextLine();
                updatedContent.append(line).append("\n");
            }
            
            reader.close();
            
            
            JTextArea area=new JTextArea(updatedContent.toString(),20,40);                         
            area.setEditable(false);
            JScrollPane scroll=new JScrollPane(area);
            JOptionPane.showMessageDialog(this,scroll);
            
        }catch(FileNotFoundException e){
            JOptionPane.showMessageDialog(this, "Error");
        }
    }//GEN-LAST:event_Total_Patient_ButtonActionPerformed

    private void Total_Appointments_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Total_Appointments_ButtonActionPerformed

        
        
        StringBuilder updatedContent=new StringBuilder();                              
        
        try{
            File file=new File("Appointment.txt");
            Scanner reader=new Scanner(file);
            
            while(reader.hasNextLine()){
                String line= reader.nextLine();
                updatedContent.append(line).append("\n");
            }
            
            reader.close();
            
            
            JTextArea area=new JTextArea(updatedContent.toString(),20,40);                         
            area.setEditable(false);
            JScrollPane scroll=new JScrollPane(area);
            JOptionPane.showMessageDialog(this,scroll);
            
        }catch(FileNotFoundException e){
            JOptionPane.showMessageDialog(this, "Error");
        }
    }//GEN-LAST:event_Total_Appointments_ButtonActionPerformed

    private void Total_Staff_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Total_Staff_ButtonActionPerformed

        
        
        StringBuilder updatedContent=new StringBuilder();                              
        
        try{
            File file=new File("Staff.txt");
            Scanner reader=new Scanner(file);
            
            while(reader.hasNextLine()){
                String line= reader.nextLine();
                updatedContent.append(line).append("\n");
            }
            
            reader.close();
            
            
            JTextArea area=new JTextArea(updatedContent.toString(),20,40);                         
            area.setEditable(false);
            JScrollPane scroll=new JScrollPane(area);
            JOptionPane.showMessageDialog(this,scroll);
            
        }catch(FileNotFoundException e){
            JOptionPane.showMessageDialog(this, "Error");
        }
    }//GEN-LAST:event_Total_Staff_ButtonActionPerformed

    private void Exit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Exit_ButtonActionPerformed

        Main_menu nextPage=new Main_menu();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Exit_ButtonActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new View_Dashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Exit_Button;
    private javax.swing.JButton Total_Appointments_Button;
    private javax.swing.JButton Total_Patient_Button;
    private javax.swing.JButton Total_Staff_Button;
    // End of variables declaration//GEN-END:variables
}
