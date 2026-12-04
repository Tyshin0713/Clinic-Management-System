package Admin;


import java.io.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class Add_Staff_Schedule extends javax.swing.JFrame {
    
    private DefaultTableModel model=new DefaultTableModel();
    private String[] columnName={"Date","Doctor ID 1","Doctor ID 2","Doctor ID (Extra)","Nurse ID 1","Nurse ID 2","Nurse ID 3","Nurse ID (Extra)","Shift"};
    private int row=-1;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Add_Staff_Schedule.class.getName());
    public Add_Staff_Schedule() {
        model.setColumnIdentifiers(columnName);
        initComponents();
        LoopDataIntoTable("Staff_Schedule.txt");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        Shift_TextField = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        Add_Button = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        Edit_Button = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        Date_TextField = new javax.swing.JTextField();
        Nurse_ID1_TextField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        Staff_Table = new javax.swing.JTable();
        Doctor_ID1_TextField = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        Doctor_ID2_TextField = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        Doctor_ID3_TextField = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        Nurse_ID2_TextField = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        Nurse_ID3_TextField = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        Nurse_ID4_TextField = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Date");

        jLabel2.setText("Doctor ID:");

        Add_Button.setText("Add");
        Add_Button.addActionListener(this::Add_ButtonActionPerformed);

        jLabel3.setText("Nurse ID:");

        Edit_Button.setText("Exit");
        Edit_Button.addActionListener(this::Edit_ButtonActionPerformed);

        jLabel5.setText("Shift");

        Staff_Table.setModel(model);
        Staff_Table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Staff_TableMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(Staff_Table);

        jLabel6.setText("Doctor ID:");

        jLabel7.setText("Doctor ID:");

        jLabel8.setText("(Required)");

        jLabel9.setText("(Required)");

        jLabel10.setText("(Optional) exp: D001,D002");

        jLabel11.setText("Nurse ID:");

        jLabel12.setText("Nurse ID:");

        jLabel13.setText("Nurse ID:");

        jLabel14.setText("(Required)");

        jLabel15.setText("(Required)");

        jLabel16.setText("(Required)");

        jLabel17.setText("(Optional) exp: N001,N002");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Add_Button)
                            .addComponent(Edit_Button, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap(79, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Nurse_ID1_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9)
                                    .addComponent(Doctor_ID1_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(18, 18, 18)
                                .addComponent(Date_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Doctor_ID3_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8)
                                    .addComponent(Doctor_ID2_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel14)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Nurse_ID3_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel15)
                                    .addComponent(Nurse_ID2_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel16)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel17)
                                    .addComponent(Nurse_ID4_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Shift_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 591, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(Date_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addGap(3, 3, 3)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Doctor_ID1_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel14)
                .addGap(1, 1, 1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Doctor_ID2_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(4, 4, 4)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Doctor_ID3_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Nurse_ID1_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(2, 2, 2)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Nurse_ID2_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addGap(2, 2, 2)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Nurse_ID3_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel17)
                .addGap(2, 2, 2)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Nurse_ID4_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Shift_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(18, 18, 18)
                .addComponent(Add_Button)
                .addGap(18, 18, 18)
                .addComponent(Edit_Button)
                .addContainerGap(47, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    public void clearTextField(){
        Date_TextField.setText("");
        Doctor_ID1_TextField.setText("");
        Doctor_ID2_TextField.setText("");
        Doctor_ID3_TextField.setText("");
        Nurse_ID1_TextField.setText("");
        Nurse_ID2_TextField.setText("");
        Nurse_ID3_TextField.setText("");
        Nurse_ID4_TextField.setText("");
        Shift_TextField.setText("");
    }
    
    public void LoopDataIntoTable(String filename){
        try{
            FileReader fr=new FileReader(filename);
            BufferedReader br = new BufferedReader(fr);
            
            String line;
            String[] data=new String[9];
            int index=0;
            
            while((line=br.readLine())!=null){
                if(line.startsWith("Date:")){
                data[0] = line.substring(5).trim();
            }else if(line.startsWith("Doctor ID 1:")){
                data[1] = line.substring(12).trim();
            }else if(line.startsWith("Doctor ID 2:")){
                data[2] = line.substring(12).trim();
            }else if(line.startsWith("Doctor ID (Extra):")){
                data[3] = line.substring(18).trim();
            }else if(line.startsWith("Nurse ID 1:")){
                data[4] = line.substring(11).trim();
            }else if(line.startsWith("Nurse ID 2:")){
                data[5] = line.substring(11).trim();
            }else if(line.startsWith("Nurse ID 3:")){
                data[6] = line.substring(11).trim();
            }else if(line.startsWith("Nurse ID (Extra):")){
                data[7] = line.substring(17).trim();
            }else if(line.startsWith("Shift:")){
                data[8] = line.substring(6).trim();
            }
                
                if(line.equals("-------------------------------")){
                    
                    model.addRow(data);
                    
                    data=new String[9];
                }
            }
            br.close();
            fr.close();
        }catch(IOException e){
            JOptionPane.showMessageDialog(this,"Error!");
        }
    }
    private void Add_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_ButtonActionPerformed

        String date=Date_TextField.getText();
        String doctorID1=Doctor_ID1_TextField.getText();
        String doctorID2=Doctor_ID2_TextField.getText();
        String doctorID3=Doctor_ID3_TextField.getText();
        String nurseID1=Nurse_ID1_TextField.getText();
        String nurseID2=Nurse_ID2_TextField.getText();
        String nurseID3=Nurse_ID3_TextField.getText();
        String nurseID4=Nurse_ID4_TextField.getText();
        String shift=Shift_TextField.getText();

        if(date.isEmpty()|| doctorID1.isEmpty()||doctorID2.isEmpty()|| nurseID1.isEmpty()||nurseID2.isEmpty()||nurseID3.isEmpty()|| shift.isEmpty()){

            JOptionPane.showMessageDialog(null,"All fields are required!");
            return;
        }

        String newRow[]={date,doctorID1,doctorID2,doctorID3,nurseID1,nurseID2,nurseID3,nurseID4,shift};

        model.addRow(newRow);

        clearTextField();
        

        try{
            FileWriter writer=new FileWriter("Staff_Schedule.txt",true);

            writer.write("Date: "+date+"\n");
            writer.write("Doctor ID 1: "+doctorID1+"\n");
            writer.write("Doctor ID 2: "+doctorID2+"\n");
            writer.write("Doctor ID (Extra): "+doctorID3+"\n");
            writer.write("Nurse ID 1: "+nurseID1+"\n");
            writer.write("Nurse ID 2: "+nurseID2+"\n");
            writer.write("Nurse ID 3: "+nurseID3+"\n");
            writer.write("Nurse ID (Extra): "+nurseID4+"\n");
            writer.write("Shift: "+shift+"\n");
            writer.write("-------------------------------\n");

            writer.close();

            JOptionPane.showMessageDialog(this,"Updated Successfully!");

        }catch(IOException e){
            JOptionPane.showMessageDialog(this,"Error!");
        }
    }//GEN-LAST:event_Add_ButtonActionPerformed

    private void Edit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Edit_ButtonActionPerformed

        Manage_Staff_Schedule nextPage=new Manage_Staff_Schedule();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Edit_ButtonActionPerformed

    private void Staff_TableMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Staff_TableMouseReleased
        row=Staff_Table.getSelectedRow();
        
        String date=String.valueOf(model.getValueAt(row,0));
        String Doctor1=String.valueOf(model.getValueAt(row,1));
        String Doctor2=String.valueOf(model.getValueAt(row,2));
        String Doctor3=String.valueOf(model.getValueAt(row,3));
        String Nurse1=String.valueOf(model.getValueAt(row,4));
        String Nurse2=String.valueOf(model.getValueAt(row,5));
        String Nurse3=String.valueOf(model.getValueAt(row,6));
        String Nurse4=String.valueOf(model.getValueAt(row,7));
        String shift=String.valueOf(model.getValueAt(row,8));
        
        Date_TextField.setText(date);
        Doctor_ID1_TextField.setText(Doctor1);
        Doctor_ID2_TextField.setText(Doctor2);
        Doctor_ID3_TextField.setText(Doctor3);
        Nurse_ID1_TextField.setText(Nurse1);
        Nurse_ID2_TextField.setText(Nurse2);
        Nurse_ID3_TextField.setText(Nurse3);
        Nurse_ID4_TextField.setText(Nurse4);
        Shift_TextField.setText(shift);
    }//GEN-LAST:event_Staff_TableMouseReleased

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Add_Staff_Schedule().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_Button;
    private javax.swing.JTextField Date_TextField;
    private javax.swing.JTextField Doctor_ID1_TextField;
    private javax.swing.JTextField Doctor_ID2_TextField;
    private javax.swing.JTextField Doctor_ID3_TextField;
    private javax.swing.JButton Edit_Button;
    private javax.swing.JTextField Nurse_ID1_TextField;
    private javax.swing.JTextField Nurse_ID2_TextField;
    private javax.swing.JTextField Nurse_ID3_TextField;
    private javax.swing.JTextField Nurse_ID4_TextField;
    private javax.swing.JTextField Shift_TextField;
    private javax.swing.JTable Staff_Table;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
