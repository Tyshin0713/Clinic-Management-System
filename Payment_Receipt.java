package Receptionist;

import java.io.*;
import javax.swing.*;
import java.util.*;

public class Payment_Receipt extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Payment_Receipt.class.getName());
    public Payment_Receipt() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Payment_Button = new javax.swing.JButton();
        Exit_Button = new javax.swing.JButton();
        Receipt_Button = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Payment_Button.setText("Payment");
        Payment_Button.addActionListener(this::Payment_ButtonActionPerformed);

        Exit_Button.setText("Exit");
        Exit_Button.addActionListener(this::Exit_ButtonActionPerformed);

        Receipt_Button.setText("Search Receipt");
        Receipt_Button.addActionListener(this::Receipt_ButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(Exit_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Receipt_Button, javax.swing.GroupLayout.DEFAULT_SIZE, 619, Short.MAX_VALUE)
                    .addComponent(Payment_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(72, Short.MAX_VALUE)
                .addComponent(Payment_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Receipt_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Exit_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(58, 58, 58))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Payment_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Payment_ButtonActionPerformed

        Create_Payment nextPage=new Create_Payment();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Payment_ButtonActionPerformed

    private void Receipt_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Receipt_ButtonActionPerformed

        String PaymentID=javax.swing.JOptionPane.showInputDialog(this,"Payment ID: ");
        if(PaymentID==null||PaymentID.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(this, "All field is required!");
            return;
        }
        boolean found=false;
        
        try{
            File file=new File("Receipt.txt");
            Scanner reader=new Scanner(file);
            
            StringBuilder Content=new StringBuilder();
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                if(line.equals("Payment ID: "+PaymentID)){
                    found=true;
                    Content.append(line).append("\n");
                    for(int i=0;i<3;i++){
                        String info=reader.nextLine();
                        Content.append(info).append("\n");
                    }
                    
                }
            }
            reader.close();
            if(found){
                javax.swing.JOptionPane.showMessageDialog(this, "Receipt: "+Content+"\n");
            }else{
                javax.swing.JOptionPane.showMessageDialog(this, "Payment ID not found");
            }
           
        }catch (IOException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Error!");
        }
    }//GEN-LAST:event_Receipt_ButtonActionPerformed

    private void Exit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Exit_ButtonActionPerformed

        Main_menu nextPage=new Main_menu();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Exit_ButtonActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new Payment_Receipt().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Exit_Button;
    private javax.swing.JButton Payment_Button;
    private javax.swing.JButton Receipt_Button;
    // End of variables declaration//GEN-END:variables
}
