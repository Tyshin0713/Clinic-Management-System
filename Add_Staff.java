package Admin;


import java.io.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;





public class Add_Staff extends javax.swing.JFrame {   
    
    private DefaultTableModel model=new DefaultTableModel();
    private String[] columnName={"Staff ID","Name","Role","Phone Number","Username","Password"};
    private int row=-1;
    
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Add_Staff.class.getName());
    public Add_Staff() {
        initComponents();
        model.setColumnIdentifiers(columnName);
        LoopDataIntoTable("Staff.txt");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField4 = new javax.swing.JTextField();
        jSplitPane1 = new javax.swing.JSplitPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        Staff_Table = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        ID_TextField = new javax.swing.JTextField();
        Role_TextField = new javax.swing.JTextField();
        Number_TextField = new javax.swing.JTextField();
        Name_TextField = new javax.swing.JTextField();
        Pass_TextField = new javax.swing.JTextField();
        Username_TextField = new javax.swing.JTextField();
        Add_Button = new javax.swing.JButton();
        Delete_Button = new javax.swing.JButton();
        Edit_Button = new javax.swing.JButton();

        jTextField4.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Staff_Table.setModel(model);
        Staff_Table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Staff_TableMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(Staff_Table);

        jLabel1.setText("Staff ID");

        jLabel2.setText("Name");

        jLabel3.setText("Role");

        jLabel4.setText("Phone Number");

        jLabel5.setText("Username");

        jLabel6.setText("Password");

        Add_Button.setText("Add");
        Add_Button.addActionListener(this::Add_ButtonActionPerformed);

        Delete_Button.setText("Delete");
        Delete_Button.addActionListener(this::Delete_ButtonActionPerformed);

        Edit_Button.setText("Exit");
        Edit_Button.addActionListener(this::Edit_ButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Number_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Username_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(ID_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(jLabel2)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Name_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(jLabel3)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Role_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(73, 73, 73)
                            .addComponent(jLabel6)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Pass_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Add_Button, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(Delete_Button, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(Edit_Button, javax.swing.GroupLayout.Alignment.TRAILING))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 63, Short.MAX_VALUE)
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
                .addGap(61, 61, 61)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(ID_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Name_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Role_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Number_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(Username_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(Pass_TextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(Add_Button)
                .addGap(18, 18, 18)
                .addComponent(Delete_Button)
                .addGap(18, 18, 18)
                .addComponent(Edit_Button)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void clearTextField(){
        ID_TextField.setText("");
        Name_TextField.setText("");
        Role_TextField.setText("");
        Number_TextField.setText("");
        Username_TextField.setText("");
        Pass_TextField.setText("");
    }
    
    public void LoopDataIntoTable(String filename){
        try{
            FileReader fr=new FileReader(filename);
            BufferedReader br = new BufferedReader(fr);
            
            String line;
            String[] data=new String[6];
            int index=0;
            
            while((line=br.readLine())!=null){
                if(line.startsWith("Staff ID:")){
                data[0] = line.substring(9).trim();
            }else if(line.startsWith("Name:")){
                data[1] = line.substring(5).trim();
            }else if(line.startsWith("Role:")){
                data[2] = line.substring(5).trim();
            }else if(line.startsWith("Phone Number:")){
                data[3] = line.substring(13).trim();
            }else if(line.startsWith("Username:")){
                data[4] = line.substring(9).trim();
            }else if(line.startsWith("Password:")){
                data[5] = line.substring(9).trim();               
            }
      
                if(line.equals("-------------------------------")){
                    
                    model.addRow(data);
                    
                    data=new String[6];
                }
            }
            br.close();
            fr.close();
        }catch(IOException e){
            JOptionPane.showMessageDialog(this,"Error!");
        }
        
    }
    private void Add_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Add_ButtonActionPerformed

        String id=ID_TextField.getText();
        String name=Name_TextField.getText();
        String role=Role_TextField.getText();
        String number=Number_TextField.getText();
        String username=Username_TextField.getText();
        String pass=Pass_TextField.getText();
        
        if(id.isEmpty()|| name.isEmpty()|| role.isEmpty()|| number.isEmpty()|| username.isEmpty()|| pass.isEmpty()){
            
            JOptionPane.showMessageDialog(null,"All fields are required!");
            return;
        }
        
        if(!number.matches("\\d+")){
            JOptionPane.showMessageDialog(null,"Phone number must contain numbers only!");
            return;
        }
        
        if(pass.length()<8){
            JOptionPane.showMessageDialog(null,"Password must be at least 8 characters!");
            return;
        }
        
        String newRow[]={id,name,role,number,username,pass};
        
        model.addRow(newRow);
        
        clearTextField();
        
        try{
            FileWriter writer=new FileWriter("Staff.txt",true);
            
            writer.write("Staff ID: "+id+"\n");
            writer.write("Name: "+name+"\n");
            writer.write("Role: "+role+"\n");
            writer.write("Phone Number: "+number+"\n");
            writer.write("Username: "+username+"\n");
            writer.write("Password: "+pass+"\n");
            writer.write("-------------------------------\n");
            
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
                String targetID=ID_TextField.getText();
                model.removeRow(row);
                row=-1;
                clearTextField();
            try{
                File file=new File("Staff.txt");
                Scanner reader=new Scanner(file);
            
                StringBuilder updatedContent=new StringBuilder();
                StringBuilder deletedContent=new StringBuilder();
            
                boolean found=false;
            
                while(reader.hasNextLine()){
                    String line=reader.nextLine();
                
                    if(line.equals("Staff ID: "+targetID)){
                        found=true;
                    
                        deletedContent.append(line).append("\n");
                    
                        for(int i=0; i<6; i++){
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
            
                FileWriter writer=new FileWriter("Staff.txt");
                writer.write(updatedContent.toString());
                writer.close();
            
                if(found){
                    JOptionPane.showMessageDialog(this, "Successfully Deleted Staff "+targetID+"!\n"+deletedContent);
                }else{
                    JOptionPane.showMessageDialog(this, "Staff not found");
                }
            }catch(IOException e){
                JOptionPane.showMessageDialog(this, "ERROR!");
        }       
            }
        }
    }//GEN-LAST:event_Delete_ButtonActionPerformed

    private void Staff_TableMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Staff_TableMouseReleased

        row=Staff_Table.getSelectedRow();
        
        String id=String.valueOf(model.getValueAt(row,0));
        String name=String.valueOf(model.getValueAt(row,1));
        String role=String.valueOf(model.getValueAt(row,2));
        String number=String.valueOf(model.getValueAt(row,3));
        String username=String.valueOf(model.getValueAt(row,4));
        String pass=String.valueOf(model.getValueAt(row,5));
        
        ID_TextField.setText(id);
        Name_TextField.setText(name);
        Role_TextField.setText(role);
        Number_TextField.setText(number);
        Username_TextField.setText(username);
        Pass_TextField.setText(pass);
        
    }//GEN-LAST:event_Staff_TableMouseReleased

    private void Edit_ButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Edit_ButtonActionPerformed
 
        Manage_staff nextPage=new Manage_staff();
        nextPage.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_Edit_ButtonActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new Add_Staff().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add_Button;
    private javax.swing.JButton Delete_Button;
    private javax.swing.JButton Edit_Button;
    private javax.swing.JTextField ID_TextField;
    private javax.swing.JTextField Name_TextField;
    private javax.swing.JTextField Number_TextField;
    private javax.swing.JTextField Pass_TextField;
    private javax.swing.JTextField Role_TextField;
    private javax.swing.JTable Staff_Table;
    private javax.swing.JTextField Username_TextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSplitPane jSplitPane1;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables
}
