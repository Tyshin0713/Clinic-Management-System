package Receptionist;

import java.io.*;
import javax.swing.*;
import java.util.*;


public class Manage_appointments extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Manage_appointments.class.getName());
    public Manage_appointments() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(870, 300));

        jButton2.setText("Update appointment");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Cancel Appointment");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jButton4.setText("Exit");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jButton5.setText("Create Appointment");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(105, 105, 105)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(76, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed

        Create_Appointment nextPage=new Create_Appointment();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

        Update_appointment nextPage=new Update_appointment();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

        String ID_to_change=javax.swing.JOptionPane.showInputDialog(this,"Enter the appointment ID that you would like to delete: ");
        
        if(ID_to_change==null||ID_to_change.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(this, "All field is required!","ERROR",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try{
            File file=new File("Appointment.txt");
            Scanner reader=new Scanner(file);
            
            StringBuilder updatedContent=new StringBuilder();
            StringBuilder deletedContent=new StringBuilder();
            
            boolean found=false;
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                if(line.equals("Appointment ID: "+ID_to_change)){
                    found=true;
                    
                    deletedContent.append(line).append("\n");
                    
                    for(int i=0; i<8; i++){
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
            
            FileWriter writer=new FileWriter("Appointment.txt");
            writer.write(updatedContent.toString());
            writer.close();
            
            if(found){
                javax.swing.JOptionPane.showMessageDialog(this, "Successfully Deleted Appointment "+ID_to_change+"!\n"+deletedContent);
            }else{
                javax.swing.JOptionPane.showMessageDialog(this, "Appointment not found","ERROR",JOptionPane.ERROR_MESSAGE);
            }
        }catch(IOException e){
            javax.swing.JOptionPane.showMessageDialog(this, "ERROR!","ERROR",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed

        Main_menu nextPage=new Main_menu();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Manage_appointments().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    // End of variables declaration//GEN-END:variables
}
