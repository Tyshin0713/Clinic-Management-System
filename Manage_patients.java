package Receptionist;

import java.io.*;
import java.util.*;
import javax.swing.*;


public class Manage_patients extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Manage_patients.class.getName());

    public Manage_patients() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        View_patient_button = new javax.swing.JButton();
        Update_patient_button = new javax.swing.JButton();
        Exit_button = new javax.swing.JButton();
        Add_patient_button = new javax.swing.JButton();
        Delete_patient_button = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(870, 300));

        View_patient_button.setText("View Patient");
        View_patient_button.addActionListener(this::View_patient_buttonActionPerformed);

        Update_patient_button.setText("Update Patient");
        Update_patient_button.addActionListener(this::Update_patient_buttonActionPerformed);

        Exit_button.setText("Exit");
        Exit_button.addActionListener(this::Exit_buttonActionPerformed);

        Add_patient_button.setText("Add Patient");
        Add_patient_button.addActionListener(this::Add_patient_buttonActionPerformed);

        Delete_patient_button.setText("Delete Patient");
        Delete_patient_button.addActionListener(this::Delete_patient_buttonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Delete_patient_button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Add_patient_button, javax.swing.GroupLayout.DEFAULT_SIZE, 576, Short.MAX_VALUE)
                    .addComponent(View_patient_button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Update_patient_button, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Exit_button, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(74, Short.MAX_VALUE)
                .addComponent(Add_patient_button, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(View_patient_button, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Update_patient_button, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Delete_patient_button, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Exit_button, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(68, 68, 68))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void View_patient_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_View_patient_buttonActionPerformed

        try{
            StringBuilder Content=new StringBuilder();
            
            File file=new File("Patient.txt");
            Scanner reader=new Scanner(file);
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                Content.append(line).append("\n");
            }
            reader.close();
            
            JTextArea area=new JTextArea(Content.toString(),20,40);
            area.setEditable(false);
            JScrollPane scroll=new JScrollPane(area);
            JOptionPane.showMessageDialog(this,scroll);
            
        }catch(IOException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Error!");
        }
    }//GEN-LAST:event_View_patient_buttonActionPerformed

    private void Update_patient_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Update_patient_buttonActionPerformed

        Update_patients nextPage=new Update_patients();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Update_patient_buttonActionPerformed

    private void Exit_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Exit_buttonActionPerformed

        Main_menu nextPage=new Main_menu();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Exit_buttonActionPerformed

    private void Add_patient_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_patient_buttonActionPerformed

        Add_Patient nextPage=new Add_Patient();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Add_patient_buttonActionPerformed

    private void Delete_patient_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Delete_patient_buttonActionPerformed

        String ID_delete=javax.swing.JOptionPane.showInputDialog(this, "Enter the patient ID: ");
        
        if(ID_delete==null||ID_delete.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(this, "All field is required!","ERROR",JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try{
            File file=new File("Patient.txt");
            Scanner reader=new Scanner(file);
            
            StringBuilder updatedContent=new StringBuilder();
            StringBuilder deletedContent=new StringBuilder();
            
            boolean found=false;
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                if(line.equals("Patient ID: "+ID_delete)){
                    found=true;
                    deletedContent.append(line).append("\n");
                    
                    for(int i=0;i<5;i++){
                        String deleted_info=reader.nextLine();
                        deletedContent.append(deleted_info).append("\n");
                        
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
                javax.swing.JOptionPane.showMessageDialog(this, ID_delete+"has been deleted successfully!\n"+deletedContent);
            }else{
                javax.swing.JOptionPane.showMessageDialog(this, "Patient ID not found","ERROR",JOptionPane.ERROR_MESSAGE);
            }
        }catch(IOException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Error!","ERROR",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_Delete_patient_buttonActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Manage_patients().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_patient_button;
    private javax.swing.JButton Delete_patient_button;
    private javax.swing.JButton Exit_button;
    private javax.swing.JButton Update_patient_button;
    private javax.swing.JButton View_patient_button;
    // End of variables declaration//GEN-END:variables
}
