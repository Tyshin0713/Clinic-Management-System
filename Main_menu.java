package Receptionist;


public class Main_menu extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Main_menu.class.getName());
    public Main_menu() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton8 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Assign_Doctor_Nurse_Button = new javax.swing.JButton();
        Manage_Appoingments_Button = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        Collect_Payment_Receipt_Button = new javax.swing.JButton();
        Exit_button = new javax.swing.JButton();

        jButton8.setText("Coolect Payment & Generate Receipt");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(1000, 300));

        jLabel1.setText("WELCOME TO THE RECEPTIONIST PAGE");

        jLabel2.setText("PLEASE CLICK ONE OF THESE SERVICES:");

        Assign_Doctor_Nurse_Button.setText("Assign Doctor & Nurse for Appointments");
        Assign_Doctor_Nurse_Button.addActionListener(this::Assign_Doctor_Nurse_ButtonActionPerformed);

        Manage_Appoingments_Button.setText("Manage Appointments");
        Manage_Appoingments_Button.addActionListener(this::Manage_Appoingments_ButtonActionPerformed);

        jButton6.setText("Manage Patients");
        jButton6.addActionListener(this::jButton6ActionPerformed);

        Collect_Payment_Receipt_Button.setText("Collect Payment & Generate Receipt");
        Collect_Payment_Receipt_Button.addActionListener(this::Collect_Payment_Receipt_ButtonActionPerformed);

        Exit_button.setText("Exit");
        Exit_button.addActionListener(this::Exit_buttonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(213, 213, 213))
            .addGroup(layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Exit_button, javax.swing.GroupLayout.PREFERRED_SIZE, 530, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(Assign_Doctor_Nurse_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 530, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Manage_Appoingments_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 530, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 530, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Collect_Payment_Receipt_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 530, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(70, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Manage_Appoingments_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Assign_Doctor_Nurse_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Collect_Payment_Receipt_Button, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Exit_button, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed

        Manage_patients nextPage=new Manage_patients();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void Exit_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Exit_buttonActionPerformed

        System.exit(0);
    }//GEN-LAST:event_Exit_buttonActionPerformed

    private void Manage_Appoingments_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Manage_Appoingments_ButtonActionPerformed

        Manage_appointments nextPage=new Manage_appointments();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Manage_Appoingments_ButtonActionPerformed

    private void Assign_Doctor_Nurse_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Assign_Doctor_Nurse_ButtonActionPerformed

        Assign_Doctor_Nurse nextPage=new Assign_Doctor_Nurse();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Assign_Doctor_Nurse_ButtonActionPerformed

    private void Collect_Payment_Receipt_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Collect_Payment_Receipt_ButtonActionPerformed
        
        Payment_Receipt nextPage=new Payment_Receipt();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Collect_Payment_Receipt_ButtonActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Main_menu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Assign_Doctor_Nurse_Button;
    private javax.swing.JButton Collect_Payment_Receipt_Button;
    private javax.swing.JButton Exit_button;
    private javax.swing.JButton Manage_Appoingments_Button;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
