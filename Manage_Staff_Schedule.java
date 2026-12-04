package Admin;


import java.io.*;
import java.util.*;
import javax.swing.*;


public class Manage_Staff_Schedule extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Manage_Staff_Schedule.class.getName());
    
    public Manage_Staff_Schedule() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        View_Schedule_Button = new javax.swing.JButton();
        Add_Schedule_Button = new javax.swing.JButton();
        Exit_Button = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(870, 350));

        View_Schedule_Button.setText("View Schedule");
        View_Schedule_Button.addActionListener(this::View_Schedule_ButtonActionPerformed);

        Add_Schedule_Button.setText("Add Schedule");
        Add_Schedule_Button.addActionListener(this::Add_Schedule_ButtonActionPerformed);

        Exit_Button.setText("Exit");
        Exit_Button.addActionListener(this::Exit_ButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(View_Schedule_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(Add_Schedule_Button, javax.swing.GroupLayout.DEFAULT_SIZE, 643, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Exit_Button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(116, 116, 116)
                .addComponent(Add_Schedule_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(View_Schedule_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(Exit_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(83, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Exit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Exit_ButtonActionPerformed

        Main_menu nextPage=new Main_menu();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Exit_ButtonActionPerformed

    private void Add_Schedule_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_Schedule_ButtonActionPerformed

        Add_Staff_Schedule nextPage=new Add_Staff_Schedule();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Add_Schedule_ButtonActionPerformed

    private void View_Schedule_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_View_Schedule_ButtonActionPerformed

        try{
            File file=new File("Staff_Schedule.txt");
            Scanner reader=new Scanner(file);
            
            StringBuilder Content=new StringBuilder();
            
            while(reader.hasNextLine()){
                String line=reader.nextLine();
                Content.append(line).append("\n");
            }
            reader.close();
            
            JTextArea area=new JTextArea(Content.toString(),20,40);
            area.setEditable(false);
            JScrollPane scroll=new JScrollPane(area);
            JOptionPane.showMessageDialog(this,scroll);
        }catch (IOException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Error!");
        }
    }//GEN-LAST:event_View_Schedule_ButtonActionPerformed

    public static void main(String args[]) {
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

        java.awt.EventQueue.invokeLater(() -> new Manage_Staff_Schedule().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_Schedule_Button;
    private javax.swing.JButton Exit_Button;
    private javax.swing.JButton View_Schedule_Button;
    // End of variables declaration//GEN-END:variables
}
