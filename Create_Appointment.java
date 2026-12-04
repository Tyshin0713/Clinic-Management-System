package Receptionist;


import java.io.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class Create_Appointment extends javax.swing.JFrame {
    private DefaultTableModel model=new DefaultTableModel();
    private String[] columnName={"Appointment ID","Patient ID","Doctor ID","Nurse ID","Date","Time","Status","Appointment Type"};
    private int row=-1;   
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Create_Appointment.class.getName());
    public Create_Appointment() {
        model.setColumnIdentifiers(columnName);
        initComponents();
        LoopDataIntoTable("Appointment.txt");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        Appointment_Table = new javax.swing.JTable();
        Patient_ID = new javax.swing.JTextField();
        Time = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        Date = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        Add_Button = new javax.swing.JButton();
        Delete_Button = new javax.swing.JButton();
        Edit_Button = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        ID = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        Appointment = new javax.swing.JTextField();
        Status = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Appointment_Table.setModel(model);
        Appointment_Table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Appointment_TableMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(Appointment_Table);

        jLabel1.setText("Appointment ID");

        jLabel2.setText("Patient ID");

        Add_Button.setText("Add");
        Add_Button.addActionListener(this::Add_ButtonActionPerformed);

        Delete_Button.setText("Delete");
        Delete_Button.addActionListener(this::Delete_ButtonActionPerformed);

        Edit_Button.setText("Exit");
        Edit_Button.addActionListener(this::Edit_ButtonActionPerformed);

        jLabel5.setText("Date");

        jLabel6.setText("Time");

        jLabel7.setText("Status");

        jLabel8.setText("Appointment type ");

        jLabel9.setText("(Walk-In/Booking)");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(59, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(Edit_Button)
                            .addComponent(Delete_Button)
                            .addComponent(Add_Button))
                        .addGap(8, 8, 8))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Status, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ID, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Time, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Date, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Patient_ID, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(Appointment, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 591, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(Patient_ID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Date, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(44, 44, 44)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Time, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Status, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Appointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addGap(24, 24, 24)
                .addComponent(Add_Button)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Delete_Button)
                .addGap(18, 18, 18)
                .addComponent(Edit_Button)
                .addGap(59, 59, 59))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 544, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Appointment_TableMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Appointment_TableMouseReleased

        row=Appointment_Table.getSelectedRow();

        String id=String.valueOf(model.getValueAt(row,0));
        String patientID=String.valueOf(model.getValueAt(row,1));
        String date=String.valueOf(model.getValueAt(row,2));
        String time=String.valueOf(model.getValueAt(row,3));
        String status=String.valueOf(model.getValueAt(row, 4));
        String appointment=String.valueOf(model.getValueAt(row,5));

        ID.setText(id);
        Patient_ID.setText(patientID);
        Date.setText(date);
        Time.setText(time);
        Status.setText(status);
        Appointment.setText(appointment);

    }//GEN-LAST:event_Appointment_TableMouseReleased

    public void clearTextField(){
        ID.setText("");
        Patient_ID.setText("");
        Date.setText("");
        Time.setText("");
        Status.setText("");
        Appointment.setText("");
    }
    public void LoopDataIntoTable(String filename){
    try{
        FileReader fr = new FileReader(filename);
        BufferedReader br = new BufferedReader(fr);

        String line;
        String[] data = new String[8];

        while((line = br.readLine()) != null){

            if(line.startsWith("Appointment ID:")){
                data[0] = line.substring(15).trim();
            }else if(line.startsWith("Patient ID:")){
                data[1] = line.substring(11).trim();
                
            }else if(line.startsWith("Doctor ID:")){
                data[2] = line.substring(10).trim();
                
            }else if(line.startsWith("Nurse ID:")){
                data[3] = line.substring(9).trim();
                
            }else if(line.startsWith("Date:")){
                data[4] = line.substring(5).trim();
                
            }else if(line.startsWith("Time:")){
                data[5] = line.substring(5).trim();
                
            }else if(line.startsWith("Status:")){
                data[6] = line.substring(7).trim();
                
            }else if(line.startsWith("Appointment type:")){
                data[7] = line.substring(17).trim();
                
            }

            if(line.trim().equals("------------------------")){

                model.addRow(data);
                data = new String[8];
            }
        }

        br.close();
        fr.close();

    }catch(IOException e){
        JOptionPane.showMessageDialog(this,"Error!");
    }
}
    private void Add_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_ButtonActionPerformed

        String id=ID.getText();
        String patientID=Patient_ID.getText();
        String date=Date.getText();
        String time=Time.getText();
        String status=Status.getText();
        String appointment=Appointment.getText();

        if(id.isEmpty()|| patientID.isEmpty()|| date.isEmpty()|| time.isEmpty()|| status.isEmpty()|| appointment.isEmpty()){

            JOptionPane.showMessageDialog(null,"All fields are required!");
            return;
        }

        String newRow[]={id,patientID,"(NOT YET ASSIGN)","(NOT YET ASSIGN)",date,time,status,appointment};

        model.addRow(newRow);

        clearTextField();

        try{
            FileWriter writer=new FileWriter("Appointment.txt",true);

            writer.write("Appointment ID: "+id+"\n");
            writer.write("Patient ID: "+patientID+"\n");
            writer.write("Doctor ID: (NOT YET ASSIGN)\n");
            writer.write("Nurse ID: (NOT YET ASSIGN)\n");
            writer.write("Date: "+date+"\n");
            writer.write("Time: "+time+"\n");
            writer.write("Status: "+status+"\n");
            writer.write("Appointment Type: "+appointment+"\n");
            writer.write("------------------------\n");

            writer.close();

            JOptionPane.showMessageDialog(this,"Updated Successfully!");

        }catch(IOException e){
            JOptionPane.showMessageDialog(this,"Error!");
        }
    }//GEN-LAST:event_Add_ButtonActionPerformed

    private void Delete_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Delete_ButtonActionPerformed

        if(row==-1){
            JOptionPane.showMessageDialog(this,"Please selct one row");

        }else{
            int option=JOptionPane.showConfirmDialog(this,"Are you sure you want to delete?");
            if(option==0){
                String targetID=ID.getText();
                model.removeRow(row);
                row=-1;
                clearTextField();
                try{
                    File file=new File("Appointment.txt");
                    Scanner reader=new Scanner(file);

                    StringBuilder updatedContent=new StringBuilder();
                    StringBuilder deletedContent=new StringBuilder();

                    boolean found=false;

                    while(reader.hasNextLine()){
                        String line=reader.nextLine();

                        if(line.equals("Appointment ID: "+targetID)){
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
                        JOptionPane.showMessageDialog(this, "Successfully Deleted Appointment "+targetID+"!\n"+deletedContent);
                    }else{
                        JOptionPane.showMessageDialog(this, "Appointment not found");
                    }
                }catch(IOException e){
                    JOptionPane.showMessageDialog(this, "ERROR!");
                }
            }
        }
    }//GEN-LAST:event_Delete_ButtonActionPerformed

    private void Edit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Edit_ButtonActionPerformed

        Manage_appointments nextPage=new Manage_appointments();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Edit_ButtonActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Create_Appointment().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_Button;
    private javax.swing.JTextField Appointment;
    private javax.swing.JTable Appointment_Table;
    private javax.swing.JTextField Date;
    private javax.swing.JButton Delete_Button;
    private javax.swing.JButton Edit_Button;
    private javax.swing.JTextField ID;
    private javax.swing.JTextField Patient_ID;
    private javax.swing.JTextField Status;
    private javax.swing.JTextField Time;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
