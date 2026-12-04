package Admin;


import java.io.*;
import java.util.*;
import javax.swing.*;


public class Update_Staff extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Update_Staff.class.getName());

    public Update_Staff() {
        initComponents();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        Num_Button = new javax.swing.JButton();
        Role_Button = new javax.swing.JButton();
        Exit_Button = new javax.swing.JButton();
        Username_Button = new javax.swing.JButton();
        ID_to_change = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        Pass_Button1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(870, 350));

        jLabel1.setText("PLEASE CLICK WHICH ONE TO UPDATE");

        Num_Button.setText("Phone Number");
        Num_Button.addActionListener(this::Num_ButtonActionPerformed);

        Role_Button.setText("Role");
        Role_Button.addActionListener(this::Role_ButtonActionPerformed);

        Exit_Button.setText("Exit");
        Exit_Button.addActionListener(this::Exit_ButtonActionPerformed);

        Username_Button.setText("Username");
        Username_Button.addActionListener(this::Username_ButtonActionPerformed);

        ID_to_change.addActionListener(this::ID_to_changeActionPerformed);

        jLabel2.setText("Staff ID ");

        Pass_Button1.setText("Password");
        Pass_Button1.addActionListener(this::Pass_Button1ActionPerformed);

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
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Num_Button, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Exit_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Username_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Role_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(ID_to_change, javax.swing.GroupLayout.PREFERRED_SIZE, 379, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 189, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(Pass_Button1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(52, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ID_to_change, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(41, 41, 41)
                .addComponent(jLabel1)
                .addGap(33, 33, 33)
                .addComponent(Role_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Num_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Username_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Pass_Button1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Exit_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ID_to_changeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ID_to_changeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ID_to_changeActionPerformed

    private void Role_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Role_ButtonActionPerformed

        String new_role=JOptionPane.showInputDialog(this,"Enter the updated role: ");
        
        if(new_role==null||new_role.isEmpty()){
            JOptionPane.showMessageDialog(this, "This Field Is Required!");
            return;
        }
        
        try{
            File file=new File("Staff.txt");
            Scanner reader=new Scanner(file);
            
            StringBuilder updatedContent=new StringBuilder();
            
            boolean found=false;
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                if(line.equals("Staff ID: "+ ID_to_change.getText())){
                    
                    found=true;
                    
                    updatedContent.append(line).append("\n");
                    
                    String nameRole=reader.nextLine();
                    updatedContent.append(nameRole).append("\n");
                    
                    reader.nextLine();
                    
                    updatedContent.append("Role: ").append(new_role).append("\n");
                }else{
                    updatedContent.append(line).append("\n");
                    
                }
            }
            reader.close();
            
            FileWriter writer=new FileWriter("Staff.txt");
            writer.write(updatedContent.toString());
            writer.close();
            
            if(found){
                JOptionPane.showMessageDialog(this,"Successfully updated!");
            }else{
                JOptionPane.showMessageDialog(this,"Staff Not Found!");
            }
        }catch(IOException e){
            JOptionPane.showMessageDialog(this, "Error Updating File");
        }
        
        
    }//GEN-LAST:event_Role_ButtonActionPerformed

    private void Num_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Num_ButtonActionPerformed

        String new_num=JOptionPane.showInputDialog("Enter the updated phone number: ");
        
        if(new_num==null||new_num.isEmpty()){
            JOptionPane.showMessageDialog(this, "This Field Is Required!");
            return;
        }
        
        try{
            File file=new File("Staff.txt");
            Scanner reader=new Scanner(file);
            
            StringBuilder updatedContent=new StringBuilder();
            
            boolean found=false;
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                if(line.equals("Staff ID: "+ID_to_change.getText())){
                    
                    found=true;
                    
                    updatedContent.append(line).append("\n");
                    
                    String nameLine1=reader.nextLine();
                    updatedContent.append(nameLine1).append("\n");
                    
                    String roleLine=reader.nextLine();
                    updatedContent.append(roleLine).append("\n");
                    
                    reader.nextLine();
                    
                    updatedContent.append("Phone Number: ").append(new_num).append("\n");
                }else{
                    updatedContent.append(line).append("\n");
                }
            }
            reader.close();
            
            FileWriter writer=new FileWriter("Staff.txt");
            writer.write(updatedContent.toString());
            
            writer.close();
            
            if(found){
                JOptionPane.showMessageDialog(this, "Successfully Updated!");
            }else{
                JOptionPane.showMessageDialog(this, "Staff Not Found");
            }
            
        }catch(IOException e){
            JOptionPane.showMessageDialog(this, "Error Updating file");
        }
        
    }//GEN-LAST:event_Num_ButtonActionPerformed

    private void Username_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Username_ButtonActionPerformed

        String new_Username=JOptionPane.showInputDialog(this,"Enter the updated username: ");
  
        if(new_Username==null||new_Username.isEmpty()){
            JOptionPane.showMessageDialog(this, "This Field Is Required!");
            return;
        }
        
        try{
            File file=new File("Staff.txt");
            Scanner reader=new Scanner(file);
            
            StringBuilder updatedContent=new StringBuilder();
            
            boolean found=false;
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                if(line.equals("Staff ID: "+ID_to_change.getText())){
                    found=true;
                    
                    updatedContent.append(line).append("\n");
                    
                    String nameRole2=reader.nextLine();
                    updatedContent.append(nameRole2).append("\n");
                    
                    String roleLine1=reader.nextLine();
                    updatedContent.append(roleLine1).append("\n");
                    
                    String numLine1=reader.nextLine();
                    updatedContent.append(numLine1).append("\n");
                    
                    reader.nextLine();
                    
                    updatedContent.append("Username: ").append(new_Username).append("\n");
                }else{
                    updatedContent.append(line).append("\n");
                }
            }
            reader.close();
            
            FileWriter writer=new FileWriter("Staff.txt");
            writer.write(updatedContent.toString());
            writer.close();
            
            if(found){
                JOptionPane.showMessageDialog(this,"Successfully Updated!");
            }else{
                JOptionPane.showMessageDialog(this,"Staff not found");
            }
        }catch(IOException e){
            JOptionPane.showMessageDialog(this, "Error to update!");
        }
    }//GEN-LAST:event_Username_ButtonActionPerformed

    private void Exit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Exit_ButtonActionPerformed

        Manage_staff nextPage=new Manage_staff();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Exit_ButtonActionPerformed

    private void Pass_Button1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Pass_Button1ActionPerformed

        String new_pass=JOptionPane.showInputDialog(this,"Enter the updated password: ");
        
        if(new_pass==null||new_pass.isEmpty()){
            JOptionPane.showMessageDialog(this, "This Field Is Required!");
            return;
        }
        
        try{
            File file=new File("Staff.txt");
            Scanner reader=new Scanner(file);
            
            StringBuilder updatedContent=new StringBuilder();
            
            boolean found=false;
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                
                if(line.equals("Staff ID: "+ID_to_change.getText())){
                    found=true;
                    
                    updatedContent.append(line).append("\n");
                    
                    String nameRole3=reader.nextLine();
                    updatedContent.append(nameRole3).append("\n");
                    
                    String roleLine2=reader.nextLine();
                    updatedContent.append(roleLine2).append("\n");
                    
                    String numLine2=reader.nextLine();
                    updatedContent.append(numLine2).append("\n");
                    
                    String userLine2=reader.nextLine();
                    updatedContent.append(userLine2).append("\n");
                    
                    reader.nextLine();
                    
                    updatedContent.append("Password: ").append(new_pass).append("\n");
                }else{
                    updatedContent.append(line).append("\n");
                }
            }
            reader.close();
            
            FileWriter writer=new FileWriter("Staff.txt");
            writer.write(updatedContent.toString());
            writer.close();
            
            if(found){
                JOptionPane.showMessageDialog(this, "Successfully Updated!");
            }else{
                JOptionPane.showMessageDialog(this, "Staff not found");
            }
        }catch(IOException e){
            JOptionPane.showMessageDialog(this, "Error updating file");
        }
    }//GEN-LAST:event_Pass_Button1ActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new Update_Staff().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Exit_Button;
    private javax.swing.JTextField ID_to_change;
    private javax.swing.JButton Num_Button;
    private javax.swing.JButton Pass_Button1;
    private javax.swing.JButton Role_Button;
    private javax.swing.JButton Username_Button;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
